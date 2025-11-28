package ma.simo.gestion_joueure.Enities;

import jakarta.persistence.*;
import lombok.*;
import ma.simo.gestion_joueure.Client.EquipesClient;
import ma.simo.gestion_joueure.Dto.Equipe;

@Data
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Joueurs {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id ;
        private String nom ;
        private String position ;
        private int salaire ;
        private int Buts ;
        private Integer idEquipe ;
        @Transient
        private Equipe equipe;

    }

