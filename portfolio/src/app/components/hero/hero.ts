import { CommonModule } from '@angular/common';
import { Component, Input, OnInit } from '@angular/core';
import { Router, RouterOutlet } from '@angular/router';
import { PersonalInfo } from '../../models/personal-info';
import { PersonalInfoService } from '../../services/personal-info.service';

@Component({
  imports: [CommonModule],
  selector: 'app-hero',
  styleUrl: './hero.css',
  templateUrl: './hero.html',
})
export class Hero{

  @Input() personalInfo: PersonalInfo | null = null;

}
