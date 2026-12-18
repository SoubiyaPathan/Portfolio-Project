
import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { forkJoin } from 'rxjs';

import { ExperienceService } from '../../services/experienceService';

import {
  ExperienceModel
} from '../../models/experience';
import { ExperienceResponsibilityService } from '../../services/experienceResponsibilityService';

@Component({
  selector: 'app-experience',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './experience.html',
  styleUrl: './experience.css'
})
export class Experience implements OnInit {

  experience: ExperienceModel[] = [];
  loading = true;
  errorMessage = '';

  constructor(
    private experienceService: ExperienceService,
    private responsibilityService: ExperienceResponsibilityService,
    private cdr: ChangeDetectorRef
  ) { }

  ngOnInit(): void {
    this.loadExperience();
  }

  loadExperience(): void {

    forkJoin({
      experience: this.experienceService.getExperience(),
      responsibilities: this.responsibilityService.getResponsibilities()
    }).subscribe({

      next: (response) => {

        this.experience = response.experience.map(job => {

          const responsibilities = response.responsibilities
            .filter(item => Number(item.experienceId) === Number(job.id))
            .sort((a, b) => a.displayOrder - b.displayOrder);

          return {
            ...job,
            responsibilities
          };
        });

        console.log('Final Experience Data:', this.experience);
        this.cdr.detectChanges();

        this.loading = false;
      },

      error: (error) => {
        console.error('Experience API Error:', error);
        this.errorMessage = 'Unable to load professional experience.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }
}
