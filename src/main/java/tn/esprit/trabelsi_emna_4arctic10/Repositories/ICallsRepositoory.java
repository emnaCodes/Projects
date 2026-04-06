package tn.esprit.trabelsi_emna_4arctic10.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.trabelsi_emna_4arctic10.Entities.CallSkills;
import tn.esprit.trabelsi_emna_4arctic10.Entities.CallStatus;
import tn.esprit.trabelsi_emna_4arctic10.Entities.Calls;

import java.util.List;


@Repository
public interface ICallsRepositoory extends JpaRepository<Calls, Long> {

    List<Calls> findByStatus(CallStatus status);

    List<Calls> findByStatusAndAssignedAgentAgentsId(CallStatus status, Long agentsId);

    List<Calls> findByAssignedAgentIsNull();
    List<Calls> findTop5ByOrderByCallsDateTimeAsc();
    boolean existsByPhoneNumber(String phoneNumber);
    Long countByStatus(CallStatus status);

}
