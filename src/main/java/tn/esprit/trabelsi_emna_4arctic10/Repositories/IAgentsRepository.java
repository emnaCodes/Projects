package tn.esprit.trabelsi_emna_4arctic10.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Agents;

import java.util.List;


@Repository
public interface IAgentsRepository extends JpaRepository<Agents, Long> {
    List<Agents> findByAvailableTrue();
}
