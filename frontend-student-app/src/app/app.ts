import { CommonModule } from '@angular/common';
import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Student, StudentRequest } from './student';
import { StudentService } from './student.service';

@Component({
  selector: 'app-root',
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App implements OnInit {
  private readonly fb = inject(FormBuilder);
  private readonly studentService = inject(StudentService);

  students: Student[] = [];
  selectedStatus: 'active' | 'deleted' = 'active';
  editingId: number | null = null;
  loading = false;
  message = '';
  error = '';

  readonly form = this.fb.nonNullable.group({
    dni: ['', [Validators.required, Validators.pattern(/^\d{8}$/)]],
    firstName: ['', [Validators.required, Validators.maxLength(80), Validators.pattern(/^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$/)]],
    lastName: ['', [Validators.required, Validators.maxLength(120), Validators.pattern(/^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$/)]],
    promotion: ['AS241', [Validators.required, Validators.maxLength(20), Validators.pattern(/^[A-Za-z0-9-]+$/)]],
    date: [new Date().toISOString().slice(0, 10), [Validators.required]]
  });

  ngOnInit(): void {
    this.loadStudents();
  }

  get visibleStudents(): Student[] {
    return this.students.filter((student) =>
      this.selectedStatus === 'active' ? student.active : !student.active
    );
  }

  get activeCount(): number {
    return this.students.filter((student) => student.active).length;
  }

  get deletedCount(): number {
    return this.students.filter((student) => !student.active).length;
  }

  loadStudents(): void {
    this.loading = true;
    this.error = '';

    this.studentService.findAll().subscribe({
      next: (students) => {
        this.students = students;
        this.loading = false;
      },
      error: (error) => {
        this.error = this.getErrorMessage(error);
        this.loading = false;
      }
    });
  }

  save(): void {
    this.form.markAllAsTouched();
    this.message = '';
    this.error = '';

    if (this.form.invalid) {
      this.error = 'Revisa los campos marcados antes de guardar.';
      return;
    }

    const request: StudentRequest = this.form.getRawValue();
    const action = this.editingId
      ? this.studentService.update(this.editingId, request)
      : this.studentService.create(request);

    this.loading = true;
    action.subscribe({
      next: () => {
        this.message = this.editingId ? 'Estudiante actualizado correctamente.' : 'Estudiante registrado correctamente.';
        this.cancelEdit();
        this.loadStudents();
      },
      error: (error) => {
        this.error = this.getErrorMessage(error);
        this.loading = false;
      }
    });
  }

  edit(student: Student): void {
    this.editingId = student.id;
    this.message = '';
    this.error = '';
    this.form.setValue({
      dni: student.dni,
      firstName: student.firstName,
      lastName: student.lastName,
      promotion: student.promotion,
      date: student.date
    });
  }

  cancelEdit(): void {
    this.editingId = null;
    this.form.reset({
      dni: '',
      firstName: '',
      lastName: '',
      promotion: 'AS241',
      date: new Date().toISOString().slice(0, 10)
    });
  }

  delete(student: Student): void {
    this.loading = true;
    this.message = '';
    this.error = '';

    this.studentService.delete(student.id).subscribe({
      next: () => {
        this.message = `Estudiante ${student.firstName} eliminado logicamente.`;
        this.loadStudents();
      },
      error: (error) => {
        this.error = this.getErrorMessage(error);
        this.loading = false;
      }
    });
  }

  restore(student: Student): void {
    this.loading = true;
    this.message = '';
    this.error = '';

    this.studentService.restore(student.id).subscribe({
      next: () => {
        this.message = `Estudiante ${student.firstName} restaurado correctamente.`;
        this.loadStudents();
      },
      error: (error) => {
        this.error = this.getErrorMessage(error);
        this.loading = false;
      }
    });
  }

  fieldInvalid(field: keyof StudentRequest): boolean {
    const control = this.form.controls[field];
    return control.invalid && (control.dirty || control.touched);
  }

  private getErrorMessage(error: any): string {
    if (error?.error?.errors) {
      return Object.values(error.error.errors).join(' ');
    }

    if (error?.error?.message) {
      return error.error.message;
    }

    if (error?.message) {
      return error.message;
    }

    return 'Ocurrio un error al comunicarse con el backend.';
  }
}
