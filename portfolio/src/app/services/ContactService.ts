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

  private apiUrl = 'https://myportfolio-backend-kcsv.onrender.com/api/contactInfo';

  constructor(private http: HttpClient) {}

  sendMessage(contact: ContactModel): Observable<ContactResponseModel> {

    console.log('Contact service called');

    return this.http.post<ContactResponseModel>(
      this.apiUrl,
      contact
    );
  }
}