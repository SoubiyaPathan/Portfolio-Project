import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { PersonalInfo } from "../models/personal-info";
import {  TechnicalSkillModel } from "../models/technicalSkills";
import { SoftSkillModel } from "../models/softSkills";

@Injectable({
    providedIn:'root'
})
export class SoftSkillService{
    private apiUrl = 'https://myportfolio-backend-kcsv.onrender.com/api/softSkill';

    constructor(private http: HttpClient) {}

  getSoftSkills(): Observable<SoftSkillModel[]> {
    return this.http.get<SoftSkillModel[]>(this.apiUrl);
  }

}