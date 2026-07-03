import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Student, StudentRequest } from './student';

@Injectable({ providedIn: 'root' })
export class StudentService {
  private readonly apiUrl = '/v1/api/student';

  constructor(private readonly http: HttpClient) {}

  findAll(): Observable<Student[]> {
    return this.http.get<Student[]>(this.apiUrl);
  }

  create(request: StudentRequest): Observable<Student> {
    return this.http.post<Student>(this.apiUrl, request);
  }

  update(id: number, request: StudentRequest): Observable<Student> {
    return this.http.put<Student>(`${this.apiUrl}/${id}`, request);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  restore(id: number): Observable<Student> {
    return this.http.put<Student>(`${this.apiUrl}/${id}/restore`, {});
  }
}
