package tn.esprit.trabelsi_emna_4arctic10.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.trabelsi_emna_4arctic10.Entities.AISystems;
import tn.esprit.trabelsi_emna_4arctic10.Services.IAISystemsServices;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("aisystems")
public class AISystemsRestController {

    private final IAISystemsServices aiSystemsServices;

    @PostMapping("add")
    public AISystems addAISystems(@RequestBody AISystems aiSystems){
        return aiSystemsServices.addAISystems(aiSystems);
    }

    @PutMapping("update")
    public AISystems updateAISystems(@RequestBody AISystems aiSystems){
        return aiSystemsServices.updateAISystems(aiSystems);
    }

    @DeleteMapping("delete{id}")
    public void deleteAISystems(@PathVariable Long id){
        aiSystemsServices.deleteAISystemsById(id);
    }

    @GetMapping("get/{idaisystems}")
    public AISystems getById(@PathVariable("idaisystems") Long id){
        return aiSystemsServices.getByIdAISystem(id);
    }

    @GetMapping("getAll")
    public List<AISystems> getAll(){
        return aiSystemsServices.getAllAISystems();
    }
}
