import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import {
  ContactModel,
  ContactResponseModel
} from '../models/ContactModel';

@Injectable({
  providedIn: 'root'
})
export class ContactService {

  private apiUrl = 'http://localhost:8080/api/contactInfo';

  constructor(private http: HttpClient) { }


  sendMessage(contact: ContactModel): Observable<string> {
    return this.http.post(this.apiUrl, contact, {
      responseType: 'text'
    });
  }
}