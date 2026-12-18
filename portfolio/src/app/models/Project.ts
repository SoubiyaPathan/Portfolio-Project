export interface ProjectTechnologyModel {
  id: number;
  technologyName: string;
}
export interface ProjectModel {
  id: number;
  projectTitle: string;
  projectType: string;
  description: string;
  startDate: string;
  endDate: string | null;
  projectImage: string;
  githubUrl: string;
  liveUrl: string;
  displayOrder: number;

  technologies: ProjectTechnologyModel[];

}