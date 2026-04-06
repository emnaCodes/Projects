package tn.esprit.trabelsi_emna_4arctic10.Services;


import tn.esprit.trabelsi_emna_4arctic10.Entities.ProjectDetails;

import java.util.List;

public interface IProjectDetailsServices {

    ProjectDetails addProjectDetails(ProjectDetails projectDetails);
    ProjectDetails updateProjectDetails(ProjectDetails projectDetails);
    void deleteProjectDetailById(Long id);
    ProjectDetails getByIdProjectDetail(Long id);
    List<ProjectDetails> getAllProjectDetails();
}
