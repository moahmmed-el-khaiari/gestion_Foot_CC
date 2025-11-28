package ma.simo.gestion_joueure.Dto;

import jakarta.persistence.Entity;
import lombok.*;
import ma.simo.gestion_joueure.Client.EquipesClient;
@Data

@AllArgsConstructor
@NoArgsConstructor
public class ResponcesDtoJoueure {
    private Integer id;
    private String nom ;
    private String position ;
    private int salaire ;
    private int nombreDeBut ;
    private EquipesClient equipe;
}
