package tn.esprit.trabelsi_emna_4arctic10.Controllers;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Agents;
import tn.esprit.trabelsi_emna_4arctic10.Services.IAgentsServices;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("agents")
public class AgentsRestController{

    private final IAgentsServices agentsServices;

    @PostMapping("add")
    public Agents addAgents(@RequestBody Agents agents){
        return agentsServices.addAgents(agents);
    }

    @PutMapping("update")
    public Agents updateAgents(@RequestBody Agents agents){
        return agentsServices.updateAgents(agents);
    }

    @DeleteMapping("delete{id}")
    public void deleteAgents(@PathVariable Long id){
        agentsServices.deleteAgentById(id);
    }

    @GetMapping("get/{idagents}")
    public Agents getById(@PathVariable("idagents") Long id){
        return agentsServices.getByIdAgent(id);
    }

    @GetMapping("getAll")
    public List<Agents> getAll(){
        return agentsServices.getAllAgents();
    }

    @PostMapping("addAndAssignToProject")
    public Agents addAndAssignToProject(@RequestBody Agents agents) {
        return agentsServices.addAndAssignToProject(agents);
    }
    }
