export interface Student {
  id: number;
  dni: string;
  firstName: string;
  lastName: string;
  promotion: string;
  date: string;
  active: boolean;
}

export interface StudentRequest {
  dni: string;
  firstName: string;
  lastName: string;
  promotion: string;
  date: string;
}
