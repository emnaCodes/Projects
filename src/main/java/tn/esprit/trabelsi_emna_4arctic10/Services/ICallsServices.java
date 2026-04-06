package tn.esprit.trabelsi_emna_4arctic10.Services;

import tn.esprit.trabelsi_emna_4arctic10.Entities.CallSkills;
import tn.esprit.trabelsi_emna_4arctic10.Entities.CallStatus;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Calls;

import java.util.List;
import java.util.Set;

public interface ICallsServices {


    Calls addCalls(Calls calls);
    Calls updateCalls(Calls calls);
    void deleteCallById(Long id);
    Calls getByIdCall(Long id);
    List<Calls> getAllCalls();
    Calls assignToAgent(Long callsId, Long agentId);

    Calls assignToAgent(Calls calls, Long agentId);

    void assignCallToAISystem(Long callId, Long aiSystemId);

    boolean callRequiresHumanAgent(Calls call);
    void autoAssignCallsToAgents(Set<Long> callIds);
    void assignCallsToAgents(Set<Long> callsIds);

    List<Calls> getCallsByStatus(CallStatus status);
    List<Calls> getCallsByStatusAndAssignedAgentAgentsId(CallStatus status, Long agentsId);
    List<Calls> getNotAssignedCalls();
    List<Calls> findRequiredSkills(CallSkills skills);

    List<Calls> findTop5ByOrderByCallsDateTimeAsc();
    boolean existsByPhoneNumber(String phoneNumber);
    Long countByStatus(CallStatus status);

}
