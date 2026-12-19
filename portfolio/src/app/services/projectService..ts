import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { Education } from "../components/education/education";
import { EducationModel } from "../models/education";
import { ProjectModel } from "../models/Project";

@Injectable({
    providedIn:'root'
})
export class ProjectService{
    private apiUrl = 'https://myportfolio-backend-kcsv.onrender.com/api/project';

    constructor(private http: HttpClient) {}

  getProject(): Observable<ProjectModel[]> {
    return this.http.get<ProjectModel[]>(this.apiUrl);
  }

}