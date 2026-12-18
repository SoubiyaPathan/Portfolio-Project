import { Component, Input, OnChanges, SimpleChanges } from '@angular/core';
import { PersonalInfo } from '../../models/personal-info';

@Component({
  selector: 'app-about',
  standalone: true,
  imports: [],
  templateUrl: './about.html',
  styleUrl: './about.css'
})
export class About implements OnChanges {

  @Input() personalInfo: PersonalInfo | null = null;

  ngOnChanges(changes: SimpleChanges): void {
    console.log('ABOUT INPUT:', this.personalInfo);
    console.log('ALL CHANGES:', changes);
  }
}