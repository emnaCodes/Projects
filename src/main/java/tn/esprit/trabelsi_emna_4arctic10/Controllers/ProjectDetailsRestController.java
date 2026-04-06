package tn.esprit.trabelsi_emna_4arctic10.Controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.trabelsi_emna_4arctic10.Entities.ProjectDetails;
import tn.esprit.trabelsi_emna_4arctic10.Services.IProjectDetailsServices;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("projectdetails")
public class ProjectDetailsRestController {

    private final IProjectDetailsServices projectDetailsServices;

    @PostMapping("add")
    public ProjectDetails addProjectDetails(@RequestBody ProjectDetails projectDetails){
        return projectDetailsServices.addProjectDetails(projectDetails);
    }

    @PutMapping("update")
    public ProjectDetails updateProjectDetails(@RequestBody ProjectDetails projectDetails){
        return projectDetailsServices.updateProjectDetails(projectDetails);
    }

    @DeleteMapping("delete{id}")
    public void deleteProjectDetails(@PathVariable Long id){
        projectDetailsServices.deleteProjectDetailById(id);
    }

    @GetMapping("get/{idprojectdetails}")
    public ProjectDetails getById(@PathVariable("idprojectdetails") Long id){
        return projectDetailsServices.getByIdProjectDetail(id);
    }

    @GetMapping("getAll")
    public List<ProjectDetails> getAll(){
        return projectDetailsServices.getAllProjectDetails();
    }
}
