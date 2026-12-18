import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { PersonalInfo } from "../models/personal-info";

@Injectable({
    providedIn:'root'
})
export class PersonalInfoService{
    private apiUrl = 'https://portfolio-project-c9p6.vercel.app/api/personalInfo';

    constructor(private http: HttpClient) {}

  getPersonalInfo(): Observable<PersonalInfo[]> {
    return this.http.get<PersonalInfo[]>(this.apiUrl);
  }

}