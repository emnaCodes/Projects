package tn.esprit.trabelsi_emna_4arctic10.Services;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.trabelsi_emna_4arctic10.Entities.*;
import tn.esprit.trabelsi_emna_4arctic10.Repositories.IAISystemsRepository;
import tn.esprit.trabelsi_emna_4arctic10.Repositories.IAgentsRepository;
import tn.esprit.trabelsi_emna_4arctic10.Repositories.ICallsRepositoory;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@RequiredArgsConstructor // khir bch kol manzid des repo ygenery auto les cconstructors
@Service
public class CallsServicesImpl implements ICallsServices{

    private final ICallsRepositoory callsRepositoory;
    private final IAgentsRepository agentsRepository;
    private final IAISystemsRepository aiSystemsRepository;
    //private final IAISystemsRepository aiSystemsRepository;
    @Override
    public Calls addCalls(Calls calls) {
        calls.setCallsDateTime(LocalDateTime.now());
        calls.setStatus(CallStatus.ON_HOLD);
        return callsRepositoory.save(calls);
    }
    @Override
    public Calls updateCalls(Calls calls) {
        return callsRepositoory.save(calls);
    }
    @Override
    public void deleteCallById(Long id) {
        callsRepositoory.deleteById(id);

    }
    @Override
    public Calls getByIdCall(Long id) {
        return callsRepositoory.findById(id).orElseThrow(() -> new EntityNotFoundException("calls not found"));
    }
    @Override
    public List<Calls> getAllCalls() {
        return callsRepositoory.findAll();
    }
    @Override
    public Calls assignToAgent(Long callsId, Long agentId) {
        Calls call= callsRepositoory.findById(callsId).orElseThrow(()-> new EntityNotFoundException("calls not found"));
        Agents agent= agentsRepository.findById(agentId).orElse(null);

        if (call!= null && agent!= null && agent.isAvailable())
        {
            call.setStatus(CallStatus.IN_PROGRESS);//affectation
            call.setAssignedAgent(agent);
            agent.setAvailable(false);

            callsRepositoory.save(call);
            agentsRepository.save(agent);
        }
        return callsRepositoory.save(call);
    }
    @Override
    public Calls assignToAgent(Calls calls, Long agentId) {
        Agents agent= agentsRepository.findById(agentId).orElse(null);
        calls.setAssignedAgent(agent);
        return callsRepositoory.save(calls);
    }
    @Override
    public void assignCallToAISystem(Long callId, Long aiSystemId) {
        Calls call = callsRepositoory.findById(callId).orElse(null);
        AISystems aiSystem = aiSystemsRepository.findById(aiSystemId).orElse(null);
        if (call != null && aiSystem != null && aiSystem.isAvailable()) {
            if (aiSystem.getMycalls().size() < 2) {
                call.setAssignedAISystem(aiSystem);
                callsRepositoory.save(call);
            } else {
                System.out.println("Le système IA a atteint sa capacité maximale qui est 2 appels");
            }
        }
}
    @Override
    public boolean callRequiresHumanAgent(Calls call) {
        if (call.getRequiredSkills() == null) {
            return false;
        }
        return call.getRequiredSkills().contains(CallSkills.TECHNICAL_SUPPORT);
    }

    @Override
    public void autoAssignCallsToAgents(Set<Long> callIds){
        List<Agents> availableAgents = agentsRepository.findByAvailableTrue();

        for (Long callId : callIds) {
            Calls call = callsRepositoory.findById(callId).orElse(null);

            if (call != null && callRequiresHumanAgent(call)) {
                for (Agents agent : availableAgents) {
                    boolean hasMatchingSkill = call.getRequiredSkills().stream()
                            .anyMatch(skill -> agent.getSkills().contains(skill));

                    if (hasMatchingSkill) {
                        call.setAssignedAgent(agent);
                        call.setStatus(CallStatus.IN_PROGRESS);
                        callsRepositoory.save(call);
                        break;
                    }
                }
            }
        }
    }

    @Override
    public void assignCallsToAgents(Set<Long> callsIds) {
        for (Long callId : callsIds) {
            Calls call = callsRepositoory.findById(callId).orElse(null);

            if (call != null) {
                if (callRequiresHumanAgent(call)) {
                    List<Agents> availableAgents = agentsRepository.findByAvailableTrue();

                    for (Agents agent : availableAgents) {
                        boolean isCompetent = call.getRequiredSkills().stream()
                                .anyMatch(skill -> agent.getSkills().contains(skill));

                        if (isCompetent) {
                            call.setAssignedAgent(agent);
                            call.setStatus(CallStatus.IN_PROGRESS);
                            agent.setAvailable(false);
                            agentsRepository.save(agent);
                            callsRepositoory.save(call);
                            break;
                    }
                }
            }
        }
    }

    }

    @Override
    public List<Calls> getCallsByStatus(CallStatus status) {
        return callsRepositoory.findByStatus(status);
    }

    @Override
    public List<Calls> getCallsByStatusAndAssignedAgentAgentsId(CallStatus status, Long agentsId) {
        return callsRepositoory.findByStatusAndAssignedAgentAgentsId(status , agentsId);
    }

    @Override
    public List<Calls> getNotAssignedCalls() {
        return callsRepositoory.findByAssignedAgentIsNull();
    }

    @Override
    public List<Calls> findRequiredSkills(CallSkills skills) {
        return List.of();
    }

    @Override
    public List<Calls> findTop5ByOrderByCallsDateTimeAsc() {
        return callsRepositoory.findTop5ByOrderByCallsDateTimeAsc();
    }

    @Override
    public boolean existsByPhoneNumber(String phoneNumber) {
        return callsRepositoory.existsByPhoneNumber(phoneNumber);
    }

    @Override
    public Long countByStatus(CallStatus status) {
        return callsRepositoory.countByStatus(status);
    }


}
