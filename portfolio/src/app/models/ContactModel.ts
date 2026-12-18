// export interface ContactModel {
//   id: number;
//   visitorName: string;
//   visitorEmail: string;
//   subject: string;
//   message: string;
//   createdAt: string;
//   isRead: boolean;
// }

export interface ContactModel {
  visitorName: string;
  visitorEmail: string;
  subject: string;
  message: string;
}

// Model for data returned by the backend
export interface ContactResponseModel extends ContactModel {
  id: number;
  createdAt: string;
  isRead: boolean;
}