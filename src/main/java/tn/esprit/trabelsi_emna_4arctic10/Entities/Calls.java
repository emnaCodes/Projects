package tn.esprit.trabelsi_emna_4arctic10.Entities;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.LocalDateTime;
import java.util.Set;
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@ToString
@AllArgsConstructor //tasna3nalk un constructor fih tous les attribbuts
@NoArgsConstructor //tasna3nalk un constructor par default l howa sans params alhh? alakhater howa nrmllement l par defaut existe default par contre ki naeml AllArgsConstructor donc nwali lezm nhot NoArgsConstructor
//@RequiredArgsConstructor// k nhb naeml constructor avec mes elements required naeml RequiredArgsConstructor
//@Builder() //heya l taemali des constructor parametreee et personalisee selon choix mteaii mtea l attributs l nhb alehom
@Entity
public class Calls {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long callsId;
    @Column(unique = true, nullable = false) //ce sont les contraintes d'integrite(kima length fama required et ...
    LocalDateTime callsDateTime;
    String phoneNumber;
    @Enumerated(EnumType.STRING)
    @ElementCollection
    Set<CallSkills> requiredSkills;
    @Enumerated(EnumType.STRING)
    CallStatus status;
    //final int test; cest une constante
    //ken jetni l relation Bidirectionnelle
    @ManyToOne
    Agents assignedAgent;
    @ManyToOne
    AISystems assignedAISystem;

}
