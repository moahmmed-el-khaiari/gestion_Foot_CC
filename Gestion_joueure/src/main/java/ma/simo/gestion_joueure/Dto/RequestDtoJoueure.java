package ma.simo.gestion_joueure.Dto;

import lombok.*;
@Data

@AllArgsConstructor
@NoArgsConstructor
public class RequestDtoJoueure {

    private String nom ;
    private String position ;
    private int salaire ;
    private int nombreDeBut ;
    private Integer idEquipe;
}
