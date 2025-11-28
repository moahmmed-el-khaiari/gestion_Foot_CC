package ma.simo.gestion_joueure.mapper;

import ma.simo.gestion_joueure.Dto.RequestDtoJoueure;
import ma.simo.gestion_joueure.Dto.ResponcesDtoJoueure;
import ma.simo.gestion_joueure.Enities.Joueurs;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class Joueuremapper {
    public Joueurs toEntity(RequestDtoJoueure dto)
    {
        Joueurs entity = new Joueurs();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }
    public ResponcesDtoJoueure toDto(Joueurs entity) {
        ResponcesDtoJoueure dto = new ResponcesDtoJoueure();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }
}
