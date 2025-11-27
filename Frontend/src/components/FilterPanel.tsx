import React, { useState, FormEvent, useRef } from 'react';
import { COUNTRIES } from '../constants/countries';
import { USER_COUNT } from '../constants/app';
import { getSelectedCountryLabels, getAllCountryCodes } from '../utils/countryUtils';

interface FilterPanelProps {
  onFetchData: (count: number, nationality: string) => void;
  loading: boolean;
}

const FilterPanel: React.FC<FilterPanelProps> = ({ onFetchData, loading }) => {
  const [selectedCountries, setSelectedCountries] = useState<string[]>([]);
  const [numberOfUsers, setNumberOfUsers] = useState<number>(USER_COUNT.DEFAULT);
  const [isDropdownOpen, setIsDropdownOpen] = useState<boolean>(false);
  const dropdownRef = useRef<HTMLDivElement>(null);

  const handleSubmit = (e: FormEvent<HTMLFormElement>): void => {
    e.preventDefault();
    const nationality = selectedCountries.join(',');
    onFetchData(numberOfUsers, nationality);
  };

  const toggleCountry = (code: string): void => {
    setSelectedCountries(prev => 
      prev.includes(code) 
        ? prev.filter(c => c !== code)
        : [...prev, code]
    );
  };

  const clearAllCountries = (): void => {
    setSelectedCountries([]);
  };

  const selectAllCountries = (): void => {
    setSelectedCountries(getAllCountryCodes());
  };

  return (
    <div className="bg-white rounded-lg shadow-md p-6 mb-8">
      <h2 className="text-xl font-semibold text-gray-900 mb-4">Filter Options</h2>
      <form onSubmit={handleSubmit}>
        <div className="grid grid-cols-1 md:grid-cols-3 gap-4 items-end">
          <div className="relative" ref={dropdownRef}>
            <label htmlFor="country" className="block text-sm font-medium text-gray-700 mb-2">
              Countries (Multi-Select)
            </label>
            <div className="relative">
              <button
                type="button"
                onClick={() => setIsDropdownOpen(!isDropdownOpen)}
                disabled={loading}
                className="w-full px-4 py-2 text-left border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent disabled:opacity-50 disabled:cursor-not-allowed transition-all bg-white flex justify-between items-center"
              >
                <span className="truncate">{getSelectedCountryLabels(selectedCountries)}</span>
                <span className="ml-2">{isDropdownOpen ? '▲' : '▼'}</span>
              </button>
              
              {isDropdownOpen && (
                <div className="absolute z-10 w-full mt-1 bg-white border border-gray-300 rounded-lg shadow-lg max-h-64 overflow-y-auto">
                  <div className="sticky top-0 bg-gray-50 border-b border-gray-200 p-2 flex gap-2">
                    <button
                      type="button"
                      onClick={selectAllCountries}
                      className="flex-1 px-3 py-1 text-xs bg-blue-100 text-blue-700 rounded hover:bg-blue-200 transition-colors"
                    >
                      Select All
                    </button>
                    <button
                      type="button"
                      onClick={clearAllCountries}
                      className="flex-1 px-3 py-1 text-xs bg-gray-100 text-gray-700 rounded hover:bg-gray-200 transition-colors"
                    >
                      Clear All
                    </button>
                  </div>
                  {COUNTRIES.map((country) => (
                    <label
                      key={country.code}
                      className="flex items-center px-4 py-2 hover:bg-gray-50 cursor-pointer transition-colors"
                    >
                      <input
                        type="checkbox"
                        checked={selectedCountries.includes(country.code)}
                        onChange={() => toggleCountry(country.code)}
                        className="w-4 h-4 text-blue-600 rounded focus:ring-2 focus:ring-blue-500"
                      />
                      <span className="ml-3 text-sm text-gray-700">{country.label}</span>
                    </label>
                  ))}
                </div>
              )}
            </div>
            
          </div>

          <div>
            <label htmlFor="numberOfUsers" className="block text-sm font-medium text-gray-700 mb-2">
              Number of Users to Fetch
            </label>
            <input
              id="numberOfUsers"
              type="number"
              min={USER_COUNT.MIN}
              max={USER_COUNT.MAX}
              value={numberOfUsers}
              onChange={(e) => setNumberOfUsers(Math.max(USER_COUNT.MIN, Math.min(USER_COUNT.MAX, parseInt(e.target.value) || USER_COUNT.MIN)))}
              disabled={loading}
              className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent disabled:opacity-50 disabled:cursor-not-allowed transition-all"
            />
          </div>

          <div>
            <button 
              type="submit" 
              disabled={loading} 
              className="w-full bg-blue-600 text-white px-6 py-2 rounded-lg font-medium hover:bg-blue-700 focus:ring-4 focus:ring-blue-300 disabled:opacity-50 disabled:cursor-not-allowed transition-all"
            >
              {loading ? '⏳ Loading...' : '📥 Fetch Data'}
            </button>
          </div>
        </div>
      </form>
    </div>
  );
};

export default FilterPanel;

