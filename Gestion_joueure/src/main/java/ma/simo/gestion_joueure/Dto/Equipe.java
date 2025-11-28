package ma.simo.gestion_joueure.Dto;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Equipe {
    private Integer num ;
    private String code ;
    private String libelle ;
}
