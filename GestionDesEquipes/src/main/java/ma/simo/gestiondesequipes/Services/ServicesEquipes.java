package ma.simo.gestiondesequipes.Services;

import jakarta.transaction.Transactional;
import ma.simo.gestiondesequipes.Dto.RequestDtoEquipe;
import ma.simo.gestiondesequipes.Dto.ResponceDtoEquipe;
import ma.simo.gestiondesequipes.Enitites.Equipes;
import ma.simo.gestiondesequipes.Mapper.EquipeMapper;
import ma.simo.gestiondesequipes.Repository.RepositoryEquipe;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Transactional
@Service
public class ServicesEquipes {
    private RepositoryEquipe repositoryEquipe;
    private EquipeMapper equipeMapper;

    public ServicesEquipes(RepositoryEquipe repositoryEquipe, EquipeMapper equipeMapper) {
        this.repositoryEquipe = repositoryEquipe;
        this.equipeMapper = equipeMapper;
    }
    public ResponceDtoEquipe createEquipe(RequestDtoEquipe requestDtoEquipe) {
        Equipes equipes = equipeMapper.toEntity(requestDtoEquipe);
        Equipes savesEquipe = repositoryEquipe.save(equipes);
        return equipeMapper.toDto(savesEquipe);

    }
    public ResponceDtoEquipe getEquipeById(Integer num) {
        Equipes equipe = repositoryEquipe.findById(num).orElseThrow();
        return equipeMapper.toDto(equipe);
    }
    public void deleteequipe(Integer num) {
        repositoryEquipe.deleteById(num);
    }
    public List<ResponceDtoEquipe> getAllEquipe(){
        List<Equipes> equipes = repositoryEquipe.findAll();
        List<ResponceDtoEquipe> responseDtoEquipesdtos = new ArrayList<>();
        for (Equipes equipe : equipes) {
            responseDtoEquipesdtos.add(equipeMapper.toDto(equipe));
        }
        return responseDtoEquipesdtos;
    }
    public ResponceDtoEquipe update(Integer num, RequestDtoEquipe requestDtoEquipe) {
        Equipes nw_Equipe = equipeMapper.toEntity(requestDtoEquipe);
        Equipes Equipe_o=  repositoryEquipe.findById(num).orElseThrow();
        if (nw_Equipe.getCode() !=null) Equipe_o.setCode(nw_Equipe.getCode());
        if(nw_Equipe.getLibelle()!=null) Equipe_o.setLibelle(nw_Equipe.getLibelle());
        Equipes savedEquipe = repositoryEquipe.save(Equipe_o);
        return equipeMapper.toDto(savedEquipe);
    }


    }




