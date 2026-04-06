package tn.esprit.trabelsi_emna_4arctic10.Controllers;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.trabelsi_emna_4arctic10.Entities.CallStatus;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Calls;
import tn.esprit.trabelsi_emna_4arctic10.Services.CallsServicesImpl;

import java.time.LocalDateTime;
import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("calls")
//http://localhost:8085/api/swagger-ui/index.html#/
public class CallsRestController {

    private final CallsServicesImpl callsServices;

    @PostMapping("add")
    public Calls addCalls(@RequestBody Calls calls) {
        return callsServices.addCalls(calls);
    }

    @PutMapping("update")
    public Calls updateCalls(@RequestBody Calls calls) {
        return callsServices.updateCalls(calls);
    }

    @DeleteMapping("delete{id}")
    public void deleteCalls(@PathVariable Long id) {
        callsServices.deleteCallById(id);
    }

    @GetMapping("get/{idcalls}")
    public Calls getById(@PathVariable("idcalls") Long id) {
        return callsServices.getByIdCall(id);
    }

    @GetMapping("getAll")
    public List<Calls> getAll() {
        return callsServices.getAllCalls();
    }

    @PutMapping("assignToAgent/{callsId}/{agentId}")
    public Calls assignToAgent(@PathVariable Long callsId, @PathVariable Long agentId) {
        return callsServices.assignToAgent(callsId, agentId);
    }

    @PostMapping("assignToAgent/{agentId}")
    public Calls assignToAgent(@RequestBody Calls calls, @PathVariable Long agentId) {
        return callsServices.assignToAgent(calls, agentId);
    }

    @PostMapping("/test-human-agent")
    public boolean testIfHumanIsRequired(@RequestBody Calls call) {
        return callsServices.callRequiresHumanAgent(call);
    }


    @GetMapping("getCallsByStatus/{status}")
    public List<Calls> getByStatus(@PathVariable CallStatus status) {
        return callsServices.getCallsByStatus(status);
    }


    @GetMapping("getByStatusAndAgent/{status}/{agentId}")
    public List<Calls> getByStatusAndAssignedAgentAgentId(@PathVariable CallStatus status,
                                                          @PathVariable Long agentId) {
        return callsServices.getCallsByStatusAndAssignedAgentAgentsId(status, agentId);
    }


    @GetMapping("getNotAssignedCalls")
    public List<Calls> getNotAssignedCalls() {
        return callsServices.getNotAssignedCalls();
    }

    @GetMapping("findTop5ByOrderByCallsDateTimeAsc")
    public List<Calls> findTop5ByOrderByCallsDateTimeAsc() {
        return callsServices.findTop5ByOrderByCallsDateTimeAsc();
    }
    @GetMapping("existsByPhoneNumber/{phoneNumber}")
    public boolean existsByPhoneNumber(@PathVariable String phoneNumber) {
        return callsServices.existsByPhoneNumber(phoneNumber);
    }
    @GetMapping("countByStatus/{status}")
    public Long countByStatus(@PathVariable CallStatus status) {
        return callsServices.countByStatus(status);
    }


}