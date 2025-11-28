package ma.simo.gestiondesequipes.Mapper;

import ma.simo.gestiondesequipes.Dto.RequestDtoEquipe;
import ma.simo.gestiondesequipes.Dto.ResponceDtoEquipe;
import ma.simo.gestiondesequipes.Enitites.Equipes;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class EquipeMapper {

    public Equipes toEntity(RequestDtoEquipe dto)
    {
        Equipes entity = new Equipes();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    public ResponceDtoEquipe toDto(Equipes entity) {
        ResponceDtoEquipe dto = new ResponceDtoEquipe();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    }



