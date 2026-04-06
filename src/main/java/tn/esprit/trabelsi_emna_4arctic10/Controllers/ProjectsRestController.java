package tn.esprit.trabelsi_emna_4arctic10.Controllers;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Projects;
import tn.esprit.trabelsi_emna_4arctic10.Services.IProjectServices;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("projects")
public class ProjectsRestController {

    private final IProjectServices projectServices;

    @PostMapping("add")
    public Projects addProjects(@RequestBody Projects projects){
        return projectServices.addProjects(projects);
    }

    @PutMapping("update")
    public Projects updateProjects(@RequestBody Projects projects){
        return projectServices.updateProjects(projects);
    }

    @DeleteMapping("delete{id}")
    public void deleteProjects(@PathVariable Long id){
        projectServices.deleteProjectById(id);
    }

    @GetMapping("get/{idprojects}")
    public Projects getById(@PathVariable("idprojects") Long id){
        return projectServices.getByIdProject(id);
    }

    @GetMapping("getAll")
    public List<Projects> getAll(){
        return projectServices.getProjects();
    }

    @PutMapping("assignToAgent/{projecgtsId}/{AgentId}")
    public Projects assignToAgent(@PathVariable Long projecgtsId, @PathVariable Long AgentId) {
        return projectServices.assignToAgent(projecgtsId, AgentId);
    }
    }
