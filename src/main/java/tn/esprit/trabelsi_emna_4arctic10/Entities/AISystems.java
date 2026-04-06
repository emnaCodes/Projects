package tn.esprit.trabelsi_emna_4arctic10.Entities;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Set;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@RequiredArgsConstructor
@Entity
public class AISystems {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long aiSystemsId;

    String type;

    boolean available;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    Set<CallSkills> skills;

    @OneToMany(mappedBy = "assignedAISystem")
    Set<Calls> mycalls;

}