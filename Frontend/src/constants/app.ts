export const USER_COUNT = {
  DEFAULT: 10,
  MIN: 1,
  MAX: 100,
} as const;

export const API_CONFIG = {
  TIMEOUT: 30000,
  BASE_URL: import.meta.env.VITE_API_URL || 'http://localhost:8080/api',
} as const;

export const API_ENDPOINTS = {
  USERS_WITH_PETS: '/users-with-pet',
} as const;

export const UI_TEXT = {
  APP_TITLE: 'Users & Their Pets',
  APP_DESCRIPTION: 'Browse users from different countries and see their beloved pets',
} as const;

export const PLACEHOLDER_IMAGE = 'https://via.placeholder.com/300x200?text=No+Pet+Image';

export const DROPDOWN_CONFIG = {
  MAX_HEIGHT: 64,
  MAX_DISPLAY_COUNTRIES: 3,
} as const;
