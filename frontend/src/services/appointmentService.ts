import apiClient from './apiClient';

export interface AppointmentData {
  doctorId: number;
  patientId: number;
  appointmentDate: string;
  reason?: string;
  notes?: string;
}

export interface AppointmentDTO {
  appointmentId: number;
  doctorId: number;
  patientId: number;
  appointmentDate: string;
  status: string;
  reason?: string;
  notes?: string;
  prescription?: string;
  diagnosis?: string;
  doctorName: string;
  doctorSpecialization: string;
  patientName: string;
  createdAt: string;
  updatedAt: string;
}

export const appointmentService = {
  bookAppointment: async (data: AppointmentData): Promise<AppointmentDTO> => {
    const response = await apiClient.post('/appointments/book', data);
    return response.data;
  },

  getAppointmentById: async (appointmentId: number): Promise<AppointmentDTO> => {
    const response = await apiClient.get(`/appointments/${appointmentId}`);
    return response.data;
  },

  getAppointmentsByDoctor: async (doctorId: number): Promise<AppointmentDTO[]> => {
    const response = await apiClient.get(`/appointments/doctor/${doctorId}`);
    return response.data;
  },

  getAppointmentsByPatient: async (patientId: number): Promise<AppointmentDTO[]> => {
    const response = await apiClient.get(`/appointments/patient/${patientId}`);
    return response.data;
  },

  getAllAppointments: async (): Promise<AppointmentDTO[]> => {
    const response = await apiClient.get('/appointments');
    return response.data;
  },

  updateAppointment: async (appointmentId: number, data: Partial<AppointmentData>): Promise<AppointmentDTO> => {
    const response = await apiClient.put(`/appointments/${appointmentId}`, data);
    return response.data;
  },

  cancelAppointment: async (appointmentId: number): Promise<void> => {
    await apiClient.put(`/appointments/${appointmentId}/cancel`);
  },

  completeAppointment: async (appointmentId: number, diagnosis: string, prescription: string): Promise<void> => {
    await apiClient.put(`/appointments/${appointmentId}/complete`, null, {
      params: { diagnosis, prescription },
    });
  },
};
