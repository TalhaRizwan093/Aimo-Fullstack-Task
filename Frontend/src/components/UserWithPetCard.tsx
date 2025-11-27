import React from 'react';
import { UserWithPet } from '../types';
import { formatDate, capitalizeFirst } from '../utils/formatterUtils';
import { getCountryLabel } from '../utils/countryUtils';
import { PLACEHOLDER_IMAGE } from '../constants/app';

interface UserWithPetCardProps {
  user: UserWithPet;
}

const UserWithPetCard: React.FC<UserWithPetCardProps> = ({ user }) => {
  const countryName = getCountryLabel(user.country) || user.country;
  return (
    <div className="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-xl transition-shadow duration-300">
      {/* Pet Image Section */}
      <div className="relative h-48 bg-gray-200 overflow-hidden">
        {user.petImage ? (
          <img 
            src={user.petImage} 
            alt={`${user.name}'s pet`}
            className="w-full h-full object-contain"
            onError={(e) => {
              const target = e.target as HTMLImageElement;
              target.src = PLACEHOLDER_IMAGE;
            }}
          />
        ) : (
          <div className="w-full h-full flex items-center justify-center text-gray-500">
            No Pet Image
          </div>
        )}
      </div>

      {/* User Info Section */}
      <div className="p-5">
        <div className="flex justify-between items-start mb-4">
          <h3 className="text-lg font-semibold text-gray-900 truncate flex-1">{user.name}</h3>
          <span className="ml-2 bg-blue-100 text-blue-800 text-xs font-medium px-2.5 py-0.5 rounded-full whitespace-nowrap">
            {user.dob?.age} years
          </span>
        </div>

        <div className="space-y-2">

          <div className="flex items-center text-sm text-gray-700">
            <span className="mr-2">👤</span>
            <span>{capitalizeFirst(user.gender)}</span>
          </div>

          <div className="flex items-center text-sm text-gray-700">
            <span className="mr-2">🌍</span>
            <span className="inline-block bg-green-100 text-green-800 px-2 py-0.5 rounded font-medium">
              {countryName}
            </span>
          </div>

          <div className="flex items-center text-sm text-gray-700">
            <span className="mr-2">📧</span>
            <span className="truncate text-blue-600 hover:underline">{user.email}</span>
          </div>

          <div className="flex items-center text-sm text-gray-700">
            <span className="mr-2">📱</span>
            <span>{user.phone}</span>
          </div>

          <div className="flex items-center text-sm text-gray-700">
            <span className="mr-2">🎂</span>
            <span>{formatDate(user.dob?.date)}</span>
          </div>
        </div>
      </div>
    </div>
  );
};

export default UserWithPetCard;

