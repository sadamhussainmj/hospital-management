import apiClient from './apiClient';

export interface DoctorData {
  email: string;
  firstName: string;
  lastName: string;
  phoneNumber: string;
  specialization: string;
  licenseNumber: string;
  experience: string;
  bio?: string;
  officeAddress?: string;
  consultationFee?: string;
}

export interface DoctorDTO {
  doctorId: number;
  email: string;
  firstName: string;
  lastName: string;
  phoneNumber: string;
  specialization: string;
  licenseNumber: string;
  experience: string;
  bio?: string;
  isAvailable: boolean;
  officeAddress?: string;
  consultationFee?: string;
  createdAt: string;
  updatedAt: string;
}

export const doctorService = {
  createDoctor: async (userId: number, data: DoctorData): Promise<DoctorDTO> => {
    const response = await apiClient.post(`/doctors/create/${userId}`, data);
    return response.data;
  },

  getDoctorById: async (doctorId: number): Promise<DoctorDTO> => {
    const response = await apiClient.get(`/doctors/${doctorId}`);
    return response.data;
  },

  getDoctorByUserId: async (userId: number): Promise<DoctorDTO> => {
    const response = await apiClient.get(`/doctors/user/${userId}`);
    return response.data;
  },

  getAllDoctors: async (): Promise<DoctorDTO[]> => {
    const response = await apiClient.get('/doctors');
    return response.data;
  },

  getDoctorsBySpecialization: async (specialization: string): Promise<DoctorDTO[]> => {
    const response = await apiClient.get(`/doctors/specialization/${specialization}`);
    return response.data;
  },

  getAvailableDoctors: async (): Promise<DoctorDTO[]> => {
    const response = await apiClient.get('/doctors/available/all');
    return response.data;
  },

  updateDoctor: async (doctorId: number, data: Partial<DoctorData>): Promise<DoctorDTO> => {
    const response = await apiClient.put(`/doctors/${doctorId}`, data);
    return response.data;
  },

  deleteDoctor: async (doctorId: number): Promise<void> => {
    await apiClient.delete(`/doctors/${doctorId}`);
  },
};
