// Type definitions for API responses

export interface DobInfo {
  date: string;
  age: number;
}

export interface UserWithPet {
  id: string;
  gender: string;
  country: string;
  name: string;
  email: string;
  dob: DobInfo;
  phone: string;
  petImage: string | null;
}

export interface Country {
  code: string;
  label: string;
}
