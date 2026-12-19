import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { PersonalInfo } from "../models/personal-info";

@Injectable({
    providedIn:'root'
})
export class PersonalInfoService{
    private apiUrl = 'https://myportfolio-backend-kcsv.onrender.com/api/personalInfo';

    constructor(private http: HttpClient) {}

  getPersonalInfo(): Observable<PersonalInfo[]> {
    return this.http.get<PersonalInfo[]>(this.apiUrl);
  }

}