import { Component, Input } from '@angular/core';
import { PersonalInfo } from '../../models/personal-info';

@Component({
  imports: [],
  selector: 'app-footer',
  styleUrl: './footer.css',
  templateUrl: './footer.html',
})
export class Footer {
   @Input() personalInfo: PersonalInfo | null = null;

}
