package ma.simo.gestiondesequipes.Dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
@Data
@Getter
@Setter

public class RequestDtoEquipe {

        private String code ;
        private String libelle ;
    }

