import { ChangeDetectorRef, Component, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';

import { ContactService } from '../../services/ContactService';
import { ContactModel } from '../../models/ContactModel';
import { finalize } from 'rxjs/operators';


@Component({
  selector: 'app-contact',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './contact.html',
  styleUrl: './contact.css'
})
export class Contact {

  contact: ContactModel = {
    visitorName: '',
    visitorEmail: '',
    subject: '',
    message: ''
  };

  successMessage = '';
  errorMessage = '';
  isSubmitting = false;
  showSuccessDialog: boolean = false;
  constructor(
    private contactService: ContactService,
    private cdr: ChangeDetectorRef
  ) { }

  @ViewChild('contactForm') contactForm!: NgForm;

  // sendMessage(): void {

  //   this.successMessage = '';
  //   this.errorMessage = '';

  //   if (this.isSubmitting || !this.contactForm.valid) {
  //     return;
  //   }

  //   this.isSubmitting = true;

  //   this.contactService.sendMessage(this.contact)
  //     .pipe(
  //       finalize(() => {
  //         this.isSubmitting = false;
  //       })
  //     )
  //     .subscribe({

  //       next: (response) => {

  //         console.log('Contact saved successfully:', response);

  //         // Clear form
  //         this.contactForm.resetForm({
  //           visitorName: '',
  //           visitorEmail: '',
  //           subject: '',
  //           message: ''
  //         });

  //         // Show custom success popup
  //         this.showSuccessDialog = true;
  //       },

  //       error: (error: any) => {

  //         console.error('Contact submission error:', error);

  //         this.errorMessage =
  //           'Unable to send your message. Please try again.';
  //       }
  //     });
  // }

  closeSuccessDialog(): void {
    this.showSuccessDialog = false;
  }

  sendMessage(): void {

    this.successMessage = '';
    this.errorMessage = '';

    if (this.isSubmitting || this.contactForm.invalid) {
      return;
    }

    this.isSubmitting = true;

    this.contactService.sendMessage(this.contact)
      .pipe(
        finalize(() => {
          this.isSubmitting = false;
          this.cdr.detectChanges();
        })
      )
      .subscribe({

        next: (response) => {

          console.log('Contact submitted:', response);

          this.contactForm.resetForm({
            visitorName: '',
            visitorEmail: '',
            subject: '',
            message: ''
          });

          this.showSuccessDialog = true;
        },

        error: (error) => {

          console.error('Contact submission failed:', error);

          this.errorMessage =
            'Unable to send your message. Please try again.';
        }
      });
  }
}