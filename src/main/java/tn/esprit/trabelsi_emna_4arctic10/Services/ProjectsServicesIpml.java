package tn.esprit.trabelsi_emna_4arctic10.Services;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Agents;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Calls;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Projects;
import tn.esprit.trabelsi_emna_4arctic10.Repositories.IAgentsRepository;
import tn.esprit.trabelsi_emna_4arctic10.Repositories.IProjectRepositoory;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProjectsServicesIpml implements IProjectServices {

    private final IProjectRepositoory projectRepositoory;
    private final IAgentsRepository agentsRepository;



    @Override
    public Projects addProjects(Projects projects) {
        return projectRepositoory.save(projects);
    }

    @Override
    public Projects updateProjects(Projects projects) {
        return projectRepositoory.save(projects);

    }

    @Override
    public void deleteProjectById(Long id) {
        projectRepositoory.deleteById(id);
    }

    @Override
    public Projects getByIdProject(Long id) {
        return projectRepositoory.findById(id).orElseThrow(() -> new EntityNotFoundException("Project not found"));
    }

    @Override
    public List<Projects> getProjects() {
        return projectRepositoory.findAll();
    }

    @Override
    public Projects assignToAgent(Long projecgtsId, Long AgentId) {
        Projects project= projectRepositoory.findById(projecgtsId).orElseThrow(()-> new EntityNotFoundException("Project not found"));
        Agents agent= agentsRepository.findById(AgentId).orElse(null);
        project.getMyagents().add(agent);//affectation
        return projectRepositoory.save(project);

    }


}