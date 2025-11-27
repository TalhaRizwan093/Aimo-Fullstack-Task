import axios, { AxiosError } from 'axios';
import { UserWithPet } from '../types';
import { API_CONFIG, API_ENDPOINTS } from '../constants/app';

const apiClient = axios.create({
  baseURL: API_CONFIG.BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
  timeout: API_CONFIG.TIMEOUT,
});

// Response interceptor for error handling
apiClient.interceptors.response.use(
  (response) => response,
  (error: AxiosError) => {
    console.error('API Error:', error);
    return Promise.reject(error);
  }
);

interface GetUsersParams {
  count: number;
  nationality?: string;
}

export const getUsersWithPet = async (
  count: number,
  nationality: string = ''
): Promise<UserWithPet[]> => {
  try {
    const params: GetUsersParams = { count };
    if (nationality && nationality.trim()) {
      params.nationality = nationality;
    }
    
    const response = await apiClient.get<UserWithPet[]>(API_ENDPOINTS.USERS_WITH_PETS, { params });
    return response.data;
  } catch (error) {
    const axiosError = error as AxiosError<{ message?: string; error?: string }>;
    console.log('axiosError.response?.status:', axiosError);
    // Handle rate limiting error specifically
    if (axiosError.response?.status === 429) {
      throw new Error(axiosError.response?.data?.message || 'Rate limit exceeded. Please wait before making more requests.');
    }
    
    throw new Error(axiosError.response?.data?.message || 'Failed to fetch users with pets');
  }
};

export default apiClient;
