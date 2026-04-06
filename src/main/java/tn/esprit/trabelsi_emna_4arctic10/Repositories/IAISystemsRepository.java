package tn.esprit.trabelsi_emna_4arctic10.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.trabelsi_emna_4arctic10.Entities.AISystems;


@Repository
public interface IAISystemsRepository extends JpaRepository<AISystems,Long> {
}
