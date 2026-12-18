import { ChangeDetectorRef, Component } from '@angular/core';
import { PersonalInfoService } from '../../services/personal-info.service';
import { TechnicalSkillService } from '../../services/technicalSkillsService';
import { TechnicalSkillModel } from '../../models/technicalSkills';
import { CommonModule } from '@angular/common';
import { SoftSkillModel } from '../../models/softSkills';
import { SoftSkillService } from '../../services/softSkillsService';

@Component({
  imports: [CommonModule],
  selector: 'app-skills',
  styleUrl: './skills.css',
  templateUrl: './skills.html',
})
export class Skills {
  constructor(
    private technicalSkillsService: TechnicalSkillService,
    private personalInfoService: PersonalInfoService,
    private softSkillsService: SoftSkillService,
    private cdr: ChangeDetectorRef) { }

  technicalSkills: TechnicalSkillModel[] = [];
  softSkills: SoftSkillModel[] = [];

  ngOnInit() {
    this.loadSkills();
  }

  loadSkills() {
    this.technicalSkillsService.getTechnicalSkills().subscribe({
      next: (data) => {
        console.log('Technical Skills Backend Data:', data);
        this.technicalSkills = data;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('TechnicalSkills API Error:', error);
        this.cdr.detectChanges();
      }
    });

    this.softSkillsService.getSoftSkills().subscribe({
      next: (data) => {
        console.log('SoftSkills Backend Data:', data);
        this.softSkills = data;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('SoftSkills API Error:', error);
        this.cdr.detectChanges();
      }
    });
  }
}
