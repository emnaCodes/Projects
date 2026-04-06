package tn.esprit.trabelsi_emna_4arctic10.Entities;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.LocalDate;
import java.util.Set;
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@RequiredArgsConstructor
@Entity
public class Projects {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long projectsId;

    String libelle;

    LocalDate startDate;

    LocalDate endDate;

    @OneToOne(cascade = {CascadeType.PERSIST,CascadeType.REMOVE})
    ProjectDetails projects;

    //ken jetni l relation Bidirectionnelle
    @ManyToMany(fetch = FetchType.EAGER)
    Set<Agents> myagents;

}
