
// import { HttpClient } from "@angular/common/http";
// import { Injectable } from "@angular/core";
// import { Observable } from "rxjs";
// import { EducationModel } from "../models/education";

// @Injectable({
//   providedIn: 'root'
// })
// export class EducationService {

//   private apiUrl = 'https://myportfolio-backend-kcsv.onrender.com/api/education';

//   constructor(private http: HttpClient) {}

//   getEducation(): Observable<EducationModel[]> {
//     return this.http.get<EducationModel[]>(this.apiUrl);
//   }
// }

import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { EducationModel } from '../models/education';

@Injectable({
  providedIn: 'root'
})
export class EducationService {

  private apiUrl = 'https://myportfolio-backend-kcsv.onrender.com/api/education';

  constructor(private http: HttpClient) {}

  getEducation(): Observable<EducationModel[]> {
    return this.http.get<EducationModel[]>(this.apiUrl);
  }
}
