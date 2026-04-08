import apiClient from './apiClient';

export interface PatientData {
  email: string;
  firstName: string;
  lastName: string;
  phoneNumber: string;
  dateOfBirth: string;
  gender: string;
  medicalHistory?: string;
  bloodType?: string;
  allergies?: string;
  emergencyContactName?: string;
  emergencyContactPhone?: string;
  address?: string;
  city?: string;
  state?: string;
  zipCode?: string;
}

export interface PatientDTO {
  patientId: number;
  email: string;
  firstName: string;
  lastName: string;
  phoneNumber: string;
  dateOfBirth: string;
  gender: string;
  medicalHistory?: string;
  bloodType?: string;
  allergies?: string;
  emergencyContactName?: string;
  emergencyContactPhone?: string;
  address?: string;
  city?: string;
  state?: string;
  zipCode?: string;
  createdAt: string;
  updatedAt: string;
}

export const patientService = {
  createPatient: async (userId: number, data: PatientData): Promise<PatientDTO> => {
    const response = await apiClient.post(`/patients/create/${userId}`, data);
    return response.data;
  },

  getPatientById: async (patientId: number): Promise<PatientDTO> => {
    const response = await apiClient.get(`/patients/${patientId}`);
    return response.data;
  },

  getPatientByUserId: async (userId: number): Promise<PatientDTO> => {
    const response = await apiClient.get(`/patients/user/${userId}`);
    return response.data;
  },

  getAllPatients: async (): Promise<PatientDTO[]> => {
    const response = await apiClient.get('/patients');
    return response.data;
  },

  updatePatient: async (patientId: number, data: Partial<PatientData>): Promise<PatientDTO> => {
    const response = await apiClient.put(`/patients/${patientId}`, data);
    return response.data;
  },

  deletePatient: async (patientId: number): Promise<void> => {
    await apiClient.delete(`/patients/${patientId}`);
  },
};
