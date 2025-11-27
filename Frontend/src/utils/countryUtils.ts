import { COUNTRIES } from '../constants/countries';
import { DROPDOWN_CONFIG } from '../constants/app';

/**
 * Get display text for selected countries
 */
export const getSelectedCountryLabels = (selectedCodes: string[]): string => {
  if (selectedCodes.length === 0) return 'All Countries';
  if (selectedCodes.length === COUNTRIES.length) return 'All Countries';

  if (selectedCodes.length <= DROPDOWN_CONFIG.MAX_DISPLAY_COUNTRIES) {
    return selectedCodes
      .map((code) => COUNTRIES.find((c) => c.code === code)?.label)
      .filter(Boolean)
      .join(', ');
  }

  return `${selectedCodes.length} countries selected`;
};

/**
 * Get country label by code
 */
export const getCountryLabel = (code: string): string | undefined => {
  return COUNTRIES.find((c) => c.code === code)?.label;
};

/**
 * Get all country codes
 */
export const getAllCountryCodes = (): string[] => {
  return COUNTRIES.map((c) => c.code);
};
