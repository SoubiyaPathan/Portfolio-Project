export interface ExperienceResponsibilityModel {
  id: number;
  experienceId: number;
  responsibility: string;
  displayOrder: number;
}

export interface ExperienceModel {
  id: number;
  companyName: string;
  jobTitle: string;
  clientName?: string;
  employmentType: string;
  startDate: string;
  endDate: string | null;
  isCurrent: boolean;
  location: string;
  responsibilities?: ExperienceResponsibilityModel[];
}