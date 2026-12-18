import { ChangeDetectorRef, Component } from '@angular/core';
import { ProjectService } from '../../services/projectService.';
import { PersonalInfoService } from '../../services/personal-info.service';
import { ProjectModel } from '../../models/Project';
import { CommonModule } from '@angular/common';

@Component({
  imports: [CommonModule],
  selector: 'app-projects',
  styleUrl: './projects.css',
  templateUrl: './projects.html',
})
export class Projects {
  constructor(
    private projectService: ProjectService,
    private personalInfoService: PersonalInfoService,
    private cdr: ChangeDetectorRef) { }

  projects: ProjectModel[] = [];

  ngOnInit() {
    this.loadProjects();
  }

  loadProjects() {
    this.projectService.getProject().subscribe({
      next: (data) => {
        console.log('Project Backend Data:', data);
        this.projects = data;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Project API Error:', error);
        this.cdr.detectChanges();
      }
    });
  }
}
