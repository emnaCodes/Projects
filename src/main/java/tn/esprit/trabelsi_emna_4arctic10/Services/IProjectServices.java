package tn.esprit.trabelsi_emna_4arctic10.Services;

import tn.esprit.trabelsi_emna_4arctic10.Entities.Agents;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Projects;

import java.util.List;

public interface IProjectServices {

    Projects addProjects(Projects projects);
    Projects updateProjects(Projects projects);
    void deleteProjectById(Long id);
    Projects getByIdProject(Long id);
    List<Projects> getProjects();

    Projects assignToAgent(Long projecgtsId, Long AgentId);


}
