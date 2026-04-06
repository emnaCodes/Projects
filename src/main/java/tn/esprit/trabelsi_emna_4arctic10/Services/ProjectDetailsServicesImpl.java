package tn.esprit.trabelsi_emna_4arctic10.Services;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.trabelsi_emna_4arctic10.Entities.ProjectDetails;
import tn.esprit.trabelsi_emna_4arctic10.Repositories.IProjectDetailsRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProjectDetailsServicesImpl implements IProjectDetailsServices {

    private final IProjectDetailsRepository projectDetailsRepository;

    @Override
    public ProjectDetails addProjectDetails(ProjectDetails projectDetails) {
        return projectDetailsRepository.save(projectDetails);
    }

    @Override
    public ProjectDetails updateProjectDetails(ProjectDetails projectDetails) {
        return projectDetailsRepository.save(projectDetails);
    }

    @Override
    public void deleteProjectDetailById(Long id) {
        projectDetailsRepository.deleteById(id);
    }

    @Override
    public ProjectDetails getByIdProjectDetail(Long id) {
        return projectDetailsRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("ProjectDetails not found"));
    }

    @Override
    public List<ProjectDetails> getAllProjectDetails() {
        return projectDetailsRepository.findAll();
    }
}