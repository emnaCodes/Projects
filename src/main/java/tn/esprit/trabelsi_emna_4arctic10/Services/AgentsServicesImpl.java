package tn.esprit.trabelsi_emna_4arctic10.Services;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Agents;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Projects;
import tn.esprit.trabelsi_emna_4arctic10.Repositories.IAgentsRepository;
import tn.esprit.trabelsi_emna_4arctic10.Repositories.IProjectRepositoory;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AgentsServicesImpl implements IAgentsServices {

    private final IAgentsRepository agentsRepository;
    private final IProjectRepositoory projectRepositoory;


    @Override
    public Agents addAgents(Agents agents) {
        return agentsRepository.save(agents);
    }

    @Override
    public Agents updateAgents(Agents agents) {
        return agentsRepository.save(agents);
    }

    @Override
    public void deleteAgentById(Long id) {
        agentsRepository.deleteById(id);
    }

    @Override
    public Agents getByIdAgent(Long id) {
        return agentsRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Agent not found"));
    }

    @Override
    public List<Agents> getAllAgents() {
        return agentsRepository.findAll();
    }

    @Transactional//(technique pas metier)pour assurer que tous les operation f service hedha sayr convenablement sinn tetaadech
    @Override
    public Agents addAndAssignToProject(Agents agents) {
        Agents newAgents = agentsRepository.save(agents);
        for (Projects aProject : newAgents.getMyprojects()){
            aProject.getMyagents().add(newAgents);
            projectRepositoory.save((aProject));
        }
        return newAgents;
    }
}