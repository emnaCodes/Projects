package tn.esprit.trabelsi_emna_4arctic10.Services;

import tn.esprit.trabelsi_emna_4arctic10.Entities.Agents;

import java.util.List;

public interface IAgentsServices {
    Agents addAgents(Agents agents);
    Agents updateAgents(Agents agents);
    void deleteAgentById(Long id);
    Agents getByIdAgent(Long id);
    List<Agents> getAllAgents();
    Agents addAndAssignToProject(Agents agents);


}
