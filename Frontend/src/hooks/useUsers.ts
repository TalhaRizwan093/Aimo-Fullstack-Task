import { useState, useCallback } from 'react';
import { getUsersWithPet } from '../services/api';
import { UserWithPet } from '../types';

interface UseUsersReturn {
  users: UserWithPet[];
  loading: boolean;
  error: string | null;
  fetchUsers: (count: number, nationality: string) => Promise<void>;
  clearError: () => void;
}

/**
 * Custom hook for managing user data fetching and state
 */
export const useUsers = (): UseUsersReturn => {
  const [users, setUsers] = useState<UserWithPet[]>([]);
  const [loading, setLoading] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);

  const fetchUsers = useCallback(async (count: number, nationality: string): Promise<void> => {
    setUsers([]); // Clear old data immediately
    setLoading(true);
    setError(null);

    try {
      const data = await getUsersWithPet(count, nationality);
      setUsers(data);
    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'An error occurred';
      setError(errorMessage);
    } finally {
      setLoading(false);
    }
  }, []);

  const clearError = useCallback(() => {
    setError(null);
  }, []);

  return {
    users,
    loading,
    error,
    fetchUsers,
    clearError,
  };
};
