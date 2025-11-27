import UserWithPetCard from './components/UserWithPetCard';
import FilterPanel from './components/FilterPanel';
import ErrorMessage from './components/ErrorMessage';
import { useUsers } from './hooks/useUsers';
import { UI_TEXT } from './constants/app';

function App() {
  const { users, loading, error, fetchUsers, clearError } = useUsers();

  return (
    <div className="min-h-screen bg-gray-50">
      <header className="bg-white border-b-2 border-gray-200 mb-8 py-8 text-center">
        <h1 className="text-3xl font-bold text-gray-900 mb-2">{UI_TEXT.APP_TITLE}</h1>
        <p className="text-gray-600">{UI_TEXT.APP_DESCRIPTION}</p>
      </header>

      <main className="max-w-7xl mx-auto px-6 pb-12">
        <FilterPanel onFetchData={fetchUsers} loading={loading} />

        {error && <ErrorMessage message={error} onClose={clearError} />}

        {loading && (
          <div className="flex flex-col items-center justify-center py-12 gap-4">
            <div className="spinner"></div>
            <p className="text-gray-600">Loading users...</p>
          </div>
        )}

        {!loading && users.length === 0 && !error && (
          <div className="text-center py-16 text-gray-600">
            <p className="text-lg">No users to display</p>
            <p className="text-sm italic mt-2">Select filters and click "Fetch Data" to load users</p>
          </div>
        )}

        {!loading && users.length > 0 && (
          <div className="my-6 text-center text-gray-600">
            <p>Showing <strong className="text-blue-600">{users.length}</strong> users</p>
          </div>
        )}

        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 mt-6">
          {users.map((user, index) => (
            <UserWithPetCard key={index} user={user} />
          ))}
        </div>
      </main>
    </div>
  );
}

export default App;

