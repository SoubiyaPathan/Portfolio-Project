import { CommonModule } from '@angular/common';
import { Component, Input, OnInit } from '@angular/core';
import { PersonalInfo } from '../../models/personal-info';
import { PersonalInfoService } from '../../services/personal-info.service';
import { Hero } from '../hero/hero';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css'
})
export class Navbar {

 @Input() personalInfo: PersonalInfo | null = null;

  education: any[] = [];
  technicalSkills: any[] = [];
  softSkills: any[] = [];
  experience: any[] = [];
  projects: any[] = [];


}