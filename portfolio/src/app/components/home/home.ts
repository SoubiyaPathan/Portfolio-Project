import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { Footer } from '../footer/footer';
import { Contact } from '../contact/contact';
import { Projects } from '../projects/projects';
import { Experience } from '../experience/experience';
import { Skills } from '../skills/skills';
import { Education } from '../education/education';
import { About } from '../about/about';
import { Hero } from '../hero/hero';
import { Navbar } from '../navbar/navbar';
import { PersonalInfo } from '../../models/personal-info';
import { PersonalInfoService } from '../../services/personal-info.service';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [
    Navbar, Hero, About, Education,
    Skills, Experience, Projects, Contact, Footer
  ],
  templateUrl: './home.html',
  styleUrl: './home.css'
})
// export class Home implements OnInit {

//   personalInfo: PersonalInfo | null = null;

//   constructor(private personalInfoService: PersonalInfoService) { }

//   ngOnInit(): void {
//     this.loadPersonalInfo();
//   }

//   loadPersonalInfo(): void {
//     this.personalInfoService.getPersonalInfo().subscribe({
//       // next: (data) => {
//       //   console.log('API RESPONSE:', data);

//       //   this.personalInfo = data?.[0] ?? null;

//       //   console.log('HOME DATA:', this.personalInfo);
//       // },
//       // error: (error) => console.error('API ERROR:', error)
//       next: (data) => {

//         console.log('API RESPONSE:', data);

//         this.personalInfo = data[0] ?? null;

//         console.log('HOME DATA UPDATED:', this.personalInfo);

//       }
//     });
//   }
// }


// Keep your other imports

export class Home implements OnInit {

  personalInfo: PersonalInfo | null = null;

  constructor(
    private personalInfoService: PersonalInfoService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.personalInfoService.getPersonalInfo().subscribe({
      next: (data) => {

        console.log('API RESPONSE:', data);

        this.personalInfo = data?.[0] ?? null;

        console.log('HOME DATA:', this.personalInfo);

        this.cdr.detectChanges();
      },
      error: (error) => console.error('API ERROR:', error)
    });
  }
}