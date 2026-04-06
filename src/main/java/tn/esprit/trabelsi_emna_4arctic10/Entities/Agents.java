package tn.esprit.trabelsi_emna_4arctic10.Entities;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.HashSet;
import java.util.Set;
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@RequiredArgsConstructor
@Entity
public class Agents {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long agentsId;

    String name;

    boolean available;

    @ElementCollection //ken set de enum
    @Enumerated(EnumType.STRING)
    Set<CallSkills> skills;

    //ken jetni l relation unidirectionnelle
    @OneToMany(mappedBy = "assignedAgent", cascade = CascadeType.REMOVE)
    Set<Calls> myCalls;


    //ken jetni l relation unidirectionnelle
    @ManyToMany(mappedBy = "myagents" ,cascade = CascadeType.REMOVE)
    Set<Projects> myprojects = new HashSet<>();
}