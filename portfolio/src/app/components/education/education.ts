import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EducationService } from '../../services/educationService';
import { EducationModel } from '../../models/education';

@Component({
  selector: 'app-education',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './education.html',
  styleUrl: './education.css'
})
export class Education implements OnInit {

  education: EducationModel[] = [];
  loading = true;

  constructor(
    private educationService: EducationService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    console.log('Education component initialized');

    this.educationService.getEducation().subscribe({
      next: (response) => {

        console.log('Education API response:', response);

        this.education = response;

        console.log('Education count:', this.education.length);

        this.loading = false;

        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Education API error:', error);
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }
}