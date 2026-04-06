package tn.esprit.trabelsi_emna_4arctic10.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Calls;
import tn.esprit.trabelsi_emna_4arctic10.Entities.ProjectDetails;


@Repository
public interface IProjectDetailsRepository extends JpaRepository<ProjectDetails, Long> {
}
