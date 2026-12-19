
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { ExperienceResponsibilityModel } from '../models/experience';

@Injectable({
  providedIn: 'root'
})
export class ExperienceResponsibilityService {

  private apiUrl = 'https://myportfolio-backend-kcsv.onrender.com/api/responsibility';

  constructor(private http: HttpClient) {}

  getResponsibilities(): Observable<ExperienceResponsibilityModel[]> {
    return this.http.get<ExperienceResponsibilityModel[]>(this.apiUrl);
  }
}
