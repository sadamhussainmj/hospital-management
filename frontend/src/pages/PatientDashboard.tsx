import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '@contexts/AuthContext';
import { patientService, PatientDTO } from '@services/patientService';
import { doctorService, DoctorDTO } from '@services/doctorService';
import { appointmentService, AppointmentDTO } from '@services/appointmentService';

const PatientDashboard: React.FC = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const [patient, setPatient] = useState<PatientDTO | null>(null);
  const [doctors, setDoctors] = useState<DoctorDTO[]>([]);
  const [appointments, setAppointments] = useState<AppointmentDTO[]>([]);
  const [loading, setLoading] = useState(true);
  const [activeTab, setActiveTab] = useState('appointments');
  const [showBookingForm, setShowBookingForm] = useState(false);
  const [bookingData, setBookingData] = useState({
    doctorId: '',
    appointmentDate: '',
    reason: '',
  });

  useEffect(() => {
    if (!user) {
      navigate('/login');
      return;
    }
    loadPatientData();
  }, [user, navigate]);

  const loadPatientData = async () => {
    try {
      setLoading(true);
      const patientData = await patientService.getPatientByUserId(user!.userId);
      setPatient(patientData);

      const appointmentsData = await appointmentService.getAppointmentsByPatient(patientData.patientId);
      setAppointments(appointmentsData);

      const doctorsData = await doctorService.getAllDoctors();
      setDoctors(doctorsData);
    } catch (error) {
      console.error('Failed to load patient data:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  const handleBookAppointment = async () => {
    if (!patient || !bookingData.doctorId || !bookingData.appointmentDate) {
      alert('Please fill all fields');
      return;
    }

    try {
      await appointmentService.bookAppointment({
        doctorId: parseInt(bookingData.doctorId),
        patientId: patient.patientId,
        appointmentDate: new Date(bookingData.appointmentDate).toISOString(),
        reason: bookingData.reason,
      });
      setShowBookingForm(false);
      setBookingData({ doctorId: '', appointmentDate: '', reason: '' });
      loadPatientData();
    } catch (error) {
      console.error('Failed to book appointment:', error);
      alert('Failed to book appointment');
    }
  };

  const handleCancelAppointment = async (appointmentId: number) => {
    if (confirm('Are you sure you want to cancel this appointment?')) {
      try {
        await appointmentService.cancelAppointment(appointmentId);
        loadPatientData();
      } catch (error) {
        console.error('Failed to cancel appointment:', error);
      }
    }
  };

  if (loading) {
    return <div className="flex justify-center items-center min-h-screen">Loading...</div>;
  }

  return (
    <div className="min-h-screen bg-gray-100">
      {/* Navbar */}
      <nav className="bg-white shadow">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex justify-between items-center h-16">
            <h1 className="text-2xl font-bold text-gray-900">Patient Dashboard</h1>
            <div className="flex items-center space-x-4">
              <span className="text-gray-700">{user?.firstName} {user?.lastName}</span>
              <button
                onClick={handleLogout}
                className="bg-red-600 text-white px-4 py-2 rounded hover:bg-red-700"
              >
                Logout
              </button>
            </div>
          </div>
        </div>
      </nav>

      <div className="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
        {/* Tabs */}
        <div className="flex space-x-4 mb-6">
          <button
            onClick={() => setActiveTab('appointments')}
            className={`px-4 py-2 rounded ${
              activeTab === 'appointments'
                ? 'bg-blue-600 text-white'
                : 'bg-white text-gray-700 hover:bg-gray-50'
            }`}
          >
            My Appointments
          </button>
          <button
            onClick={() => setActiveTab('doctors')}
            className={`px-4 py-2 rounded ${
              activeTab === 'doctors'
                ? 'bg-blue-600 text-white'
                : 'bg-white text-gray-700 hover:bg-gray-50'
            }`}
          >
            Browse Doctors
          </button>
          <button
            onClick={() => setActiveTab('profile')}
            className={`px-4 py-2 rounded ${
              activeTab === 'profile'
                ? 'bg-blue-600 text-white'
                : 'bg-white text-gray-700 hover:bg-gray-50'
            }`}
          >
            My Profile
          </button>
        </div>

        {/* Appointments Tab */}
        {activeTab === 'appointments' && (
          <div className="bg-white rounded-lg shadow">
            <div className="px-6 py-4">
              <div className="flex justify-between items-center mb-4">
                <h2 className="text-xl font-bold">My Appointments</h2>
                <button
                  onClick={() => setShowBookingForm(!showBookingForm)}
                  className="bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700"
                >
                  {showBookingForm ? 'Cancel' : 'Book Appointment'}
                </button>
              </div>

              {showBookingForm && (
                <div className="mb-6 p-4 border rounded-lg bg-gray-50">
                  <h3 className="font-bold mb-4">Book New Appointment</h3>
                  <div className="space-y-4">
                    <select
                      value={bookingData.doctorId}
                      onChange={(e) => setBookingData({ ...bookingData, doctorId: e.target.value })}
                      className="w-full border rounded px-3 py-2"
                    >
                      <option value="">Select Doctor</option>
                      {doctors.map((doc) => (
                        <option key={doc.doctorId} value={doc.doctorId}>
                          {doc.firstName} {doc.lastName} - {doc.specialization}
                        </option>
                      ))}
                    </select>
                    <input
                      type="datetime-local"
                      value={bookingData.appointmentDate}
                      onChange={(e) =>
                        setBookingData({ ...bookingData, appointmentDate: e.target.value })
                      }
                      className="w-full border rounded px-3 py-2"
                    />
                    <textarea
                      placeholder="Reason for appointment"
                      value={bookingData.reason}
                      onChange={(e) => setBookingData({ ...bookingData, reason: e.target.value })}
                      className="w-full border rounded px-3 py-2"
                    />
                    <button
                      onClick={handleBookAppointment}
                      className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
                    >
                      Book Appointment
                    </button>
                  </div>
                </div>
              )}

              {appointments.length === 0 ? (
                <p className="text-gray-500">No appointments yet</p>
              ) : (
                <div className="space-y-4">
                  {appointments.map((appointment) => (
                    <div key={appointment.appointmentId} className="border rounded-lg p-4">
                      <div className="grid grid-cols-2 gap-4">
                        <div>
                          <p className="text-sm text-gray-600">Doctor</p>
                          <p className="font-semibold">{appointment.doctorName}</p>
                          <p className="text-xs text-gray-500">{appointment.doctorSpecialization}</p>
                        </div>
                        <div>
                          <p className="text-sm text-gray-600">Date & Time</p>
                          <p className="font-semibold">
                            {new Date(appointment.appointmentDate).toLocaleString()}
                          </p>
                        </div>
                        <div>
                          <p className="text-sm text-gray-600">Status</p>
                          <p className={`font-semibold ${
                            appointment.status === 'COMPLETED' ? 'text-green-600' :
                            appointment.status === 'CANCELLED' ? 'text-red-600' :
                            'text-blue-600'
                          }`}>
                            {appointment.status}
                          </p>
                        </div>
                      </div>
                      {appointment.status === 'SCHEDULED' && (
                        <button
                          onClick={() => handleCancelAppointment(appointment.appointmentId)}
                          className="mt-4 bg-red-600 text-white px-4 py-2 rounded hover:bg-red-700"
                        >
                          Cancel Appointment
                        </button>
                      )}
                    </div>
                  ))}
                </div>
              )}
            </div>
          </div>
        )}

        {/* Doctors Tab */}
        {activeTab === 'doctors' && (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {doctors.map((doctor) => (
              <div key={doctor.doctorId} className="bg-white rounded-lg shadow p-6">
                <h3 className="text-xl font-bold">
                  {doctor.firstName} {doctor.lastName}
                </h3>
                <p className="text-blue-600 font-semibold">{doctor.specialization}</p>
                <p className="text-gray-600 text-sm">Experience: {doctor.experience} years</p>
                <p className="text-gray-600 text-sm mt-2">{doctor.bio}</p>
                {doctor.consultationFee && (
                  <p className="text-gray-800 font-semibold mt-2">Fee: ${doctor.consultationFee}</p>
                )}
                <button
                  onClick={() => {
                    setActiveTab('appointments');
                    setShowBookingForm(true);
                    setBookingData({ ...bookingData, doctorId: doctor.doctorId.toString() });
                  }}
                  className="w-full mt-4 bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
                >
                  Book Appointment
                </button>
              </div>
            ))}
          </div>
        )}

        {/* Profile Tab */}
        {activeTab === 'profile' && patient && (
          <div className="bg-white rounded-lg shadow">
            <div className="px-6 py-4">
              <h2 className="text-xl font-bold mb-4">My Profile</h2>
              <div className="grid grid-cols-2 gap-4">
                <div>
                  <label className="text-sm text-gray-600">Email</label>
                  <p className="font-semibold">{patient.email}</p>
                </div>
                <div>
                  <label className="text-sm text-gray-600">Name</label>
                  <p className="font-semibold">
                    {patient.firstName} {patient.lastName}
                  </p>
                </div>
                <div>
                  <label className="text-sm text-gray-600">DOB</label>
                  <p className="font-semibold">{patient.dateOfBirth}</p>
                </div>
                <div>
                  <label className="text-sm text-gray-600">Gender</label>
                  <p className="font-semibold">{patient.gender}</p>
                </div>
                <div>
                  <label className="text-sm text-gray-600">Blood Type</label>
                  <p className="font-semibold">{patient.bloodType || 'N/A'}</p>
                </div>
                <div>
                  <label className="text-sm text-gray-600">Allergies</label>
                  <p className="font-semibold">{patient.allergies || 'None'}</p>
                </div>
              </div>
            </div>
          </div>
        )}
      </div>
    </div>
  );
};

export default PatientDashboard;
