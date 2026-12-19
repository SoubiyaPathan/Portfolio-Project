import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { PersonalInfo } from "../models/personal-info";
import {  TechnicalSkillModel } from "../models/technicalSkills";

@Injectable({
    providedIn:'root'
})
export class TechnicalSkillService{
    private apiUrl = 'https://myportfolio-backend-kcsv.onrender.com/api/technicalSkills';

    constructor(private http: HttpClient) {}

  getTechnicalSkills(): Observable<TechnicalSkillModel[]> {
    return this.http.get<TechnicalSkillModel[]>(this.apiUrl);
  }

}