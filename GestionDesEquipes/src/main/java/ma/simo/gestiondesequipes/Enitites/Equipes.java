package ma.simo.gestiondesequipes.Enitites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Data
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Equipes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer num ;
    private String code ;
    private String libelle ;
}
