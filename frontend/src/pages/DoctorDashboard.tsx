import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '@contexts/AuthContext';
import { doctorService, DoctorDTO } from '@services/doctorService';
import { appointmentService, AppointmentDTO } from '@services/appointmentService';

const DoctorDashboard: React.FC = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const [doctor, setDoctor] = useState<DoctorDTO | null>(null);
  const [appointments, setAppointments] = useState<AppointmentDTO[]>([]);
  const [loading, setLoading] = useState(true);
  const [activeTab, setActiveTab] = useState('appointments');
  const [showProfileForm, setShowProfileForm] = useState(false);
  const [profileData, setProfileData] = useState<Partial<DoctorDTO>>({});

  useEffect(() => {
    if (!user) {
      navigate('/login');
      return;
    }
    loadDoctorData();
  }, [user, navigate]);

  const loadDoctorData = async () => {
    try {
      setLoading(true);
      const doctorData = await doctorService.getDoctorByUserId(user!.userId);
      setDoctor(doctorData);
      setProfileData(doctorData);

      const appointmentsData = await appointmentService.getAppointmentsByDoctor(doctorData.doctorId);
      setAppointments(appointmentsData);
    } catch (error) {
      console.error('Failed to load doctor data:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  const handleCompleteAppointment = async (appointmentId: number, diagnosis: string, prescription: string) => {
    try {
      await appointmentService.completeAppointment(appointmentId, diagnosis, prescription);
      loadDoctorData();
    } catch (error) {
      console.error('Failed to complete appointment:', error);
    }
  };

  const handleUpdateProfile = async () => {
    if (!doctor) return;
    try {
      await doctorService.updateDoctor(doctor.doctorId, profileData);
      setShowProfileForm(false);
      loadDoctorData();
    } catch (error) {
      console.error('Failed to update profile:', error);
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
            <h1 className="text-2xl font-bold text-gray-900">Doctor Dashboard</h1>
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
            Appointments
          </button>
          <button
            onClick={() => setActiveTab('profile')}
            className={`px-4 py-2 rounded ${
              activeTab === 'profile'
                ? 'bg-blue-600 text-white'
                : 'bg-white text-gray-700 hover:bg-gray-50'
            }`}
          >
            Profile
          </button>
        </div>

        {/* Appointments Tab */}
        {activeTab === 'appointments' && (
          <div className="bg-white rounded-lg shadow">
            <div className="px-6 py-4">
              <h2 className="text-xl font-bold mb-4">My Appointments</h2>
              {appointments.length === 0 ? (
                <p className="text-gray-500">No appointments scheduled</p>
              ) : (
                <div className="space-y-4">
                  {appointments.map((appointment) => (
                    <div key={appointment.appointmentId} className="border rounded-lg p-4">
                      <div className="grid grid-cols-2 gap-4">
                        <div>
                          <p className="text-sm text-gray-600">Patient</p>
                          <p className="font-semibold">{appointment.patientName}</p>
                        </div>
                        <div>
                          <p className="text-sm text-gray-600">Date</p>
                          <p className="font-semibold">
                            {new Date(appointment.appointmentDate).toLocaleString()}
                          </p>
                        </div>
                        <div>
                          <p className="text-sm text-gray-600">Reason</p>
                          <p className="font-semibold">{appointment.reason || 'N/A'}</p>
                        </div>
                        <div>
                          <p className="text-sm text-gray-600">Status</p>
                          <p className="font-semibold text-blue-600">{appointment.status}</p>
                        </div>
                      </div>
                      {appointment.status === 'SCHEDULED' && (
                        <button
                          onClick={() => {
                            const diagnosis = prompt('Enter diagnosis:');
                            const prescription = prompt('Enter prescription:');
                            if (diagnosis && prescription) {
                              handleCompleteAppointment(
                                appointment.appointmentId,
                                diagnosis,
                                prescription
                              );
                            }
                          }}
                          className="mt-4 bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700"
                        >
                          Complete Appointment
                        </button>
                      )}
                    </div>
                  ))}
                </div>
              )}
            </div>
          </div>
        )}

        {/* Profile Tab */}
        {activeTab === 'profile' && doctor && (
          <div className="bg-white rounded-lg shadow">
            <div className="px-6 py-4">
              <h2 className="text-xl font-bold mb-4">Doctor Profile</h2>
              <div className="space-y-4">
                <div className="grid grid-cols-2 gap-4">
                  <div>
                    <label className="text-sm text-gray-600">Email</label>
                    <p className="font-semibold">{doctor.email}</p>
                  </div>
                  <div>
                    <label className="text-sm text-gray-600">Name</label>
                    <p className="font-semibold">
                      {doctor.firstName} {doctor.lastName}
                    </p>
                  </div>
                  <div>
                    <label className="text-sm text-gray-600">Specialization</label>
                    <p className="font-semibold">{doctor.specialization}</p>
                  </div>
                  <div>
                    <label className="text-sm text-gray-600">Experience</label>
                    <p className="font-semibold">{doctor.experience} years</p>
                  </div>
                </div>

                {showProfileForm && (
                  <div className="mt-6 border-t pt-6">
                    <h3 className="font-bold mb-4">Edit Profile</h3>
                    <div className="space-y-4">
                      <textarea
                        placeholder="Bio"
                        value={profileData.bio || ''}
                        onChange={(e) => setProfileData({ ...profileData, bio: e.target.value })}
                        className="w-full border rounded px-3 py-2"
                      />
                      <input
                        type="text"
                        placeholder="Office Address"
                        value={profileData.officeAddress || ''}
                        onChange={(e) =>
                          setProfileData({ ...profileData, officeAddress: e.target.value })
                        }
                        className="w-full border rounded px-3 py-2"
                      />
                      <input
                        type="text"
                        placeholder="Consultation Fee"
                        value={profileData.consultationFee || ''}
                        onChange={(e) =>
                          setProfileData({ ...profileData, consultationFee: e.target.value })
                        }
                        className="w-full border rounded px-3 py-2"
                      />
                      <button
                        onClick={handleUpdateProfile}
                        className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
                      >
                        Save Changes
                      </button>
                    </div>
                  </div>
                )}

                {!showProfileForm && (
                  <button
                    onClick={() => setShowProfileForm(true)}
                    className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
                  >
                    Edit Profile
                  </button>
                )}
              </div>
            </div>
          </div>
        )}
      </div>
    </div>
  );
};

export default DoctorDashboard;
