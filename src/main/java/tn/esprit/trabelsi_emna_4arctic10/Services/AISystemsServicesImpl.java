package tn.esprit.trabelsi_emna_4arctic10.Services;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.trabelsi_emna_4arctic10.Entities.AISystems;
import tn.esprit.trabelsi_emna_4arctic10.Repositories.IAISystemsRepository;
import java.util.List;

@RequiredArgsConstructor
@Service
public class AISystemsServicesImpl implements IAISystemsServices {

    private final IAISystemsRepository aiSystemsRepository;

    @Override
    public AISystems addAISystems(AISystems aiSystems) {
        return aiSystemsRepository.save(aiSystems);
    }

    @Override
    public AISystems updateAISystems(AISystems aiSystems) {
        return aiSystemsRepository.save(aiSystems);
    }

    @Override
    public void deleteAISystemsById(Long id) {
        aiSystemsRepository.deleteById(id);
    }

    @Override
    public AISystems getByIdAISystem(Long id) {
        return aiSystemsRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("AISystem not found"));
    }

    @Override
    public List<AISystems> getAllAISystems() {
        return aiSystemsRepository.findAll();
    }
}