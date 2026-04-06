package tn.esprit.trabelsi_emna_4arctic10.Services;

import tn.esprit.trabelsi_emna_4arctic10.Entities.AISystems;

import java.util.List;

public interface IAISystemsServices {
    AISystems addAISystems(AISystems aiSystems);
    AISystems updateAISystems(AISystems aiSystems);
    void deleteAISystemsById(Long id);
    AISystems getByIdAISystem(Long id);
    List<AISystems> getAllAISystems();
}
