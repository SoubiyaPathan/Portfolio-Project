import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { ExperienceModel } from "../models/experience";

@Injectable({
    providedIn:'root'
})
export class ExperienceService{
    private apiUrl = 'http://localhost:8080/api/experience';

    constructor(private http: HttpClient) {}

  getExperience(): Observable<ExperienceModel[]> {
    return this.http.get<ExperienceModel[]>(this.apiUrl);
  }

}