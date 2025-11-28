package ma.simo.gestion_joueure.Services;

import jakarta.persistence.Transient;
import jakarta.transaction.Transactional;
import ma.simo.gestion_joueure.Client.EquipesClient;
import ma.simo.gestion_joueure.Dto.Equipe;
import ma.simo.gestion_joueure.Dto.RequestDtoJoueure;
import ma.simo.gestion_joueure.Dto.ResponcesDtoJoueure;
import ma.simo.gestion_joueure.Enities.Joueurs;
import ma.simo.gestion_joueure.Repository.RepositoryJoueure;
import ma.simo.gestion_joueure.mapper.Joueuremapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@Transactional
public class ServicesJoueure {
    private final RepositoryJoueure repositoryJoueure;
    private final Joueuremapper joueureMapper;
    private  EquipesClient reqEquipesClient;

    public ServicesJoueure(RepositoryJoueure repositoryJoueure, Joueuremapper joueureMapper) {
        this.repositoryJoueure = repositoryJoueure;
        this.joueureMapper = joueureMapper;
    }

    public ResponcesDtoJoueure addJoueu(RequestDtoJoueure reqJ) {
        Equipe equipe = reqEquipesClient.getEquipeByid(reqJ.getIdEquipe());
        Joueurs joueure = joueureMapper.toEntity(reqJ);
        Joueurs newJouer = repositoryJoueure.save(joueure);
        newJouer.setEquipe(reqEquipesClient.getEquipeByid(newJouer.getIdEquipe()));
        return joueureMapper.toDto(newJouer);
    }

    public ResponcesDtoJoueure getJoueu(Integer id) {
        Joueurs jouere = repositoryJoueure.findById(id).get();
        if (jouere == null) {
            return null;
        }
        Equipe equipe = reqEquipesClient.getEquipeByid(jouere.getIdEquipe());
        return joueureMapper.toDto(jouere);
    }

    public List<ResponcesDtoJoueure> getAllJoueu() {
        List<Joueurs> joueres = repositoryJoueure.findAll();
        List<ResponcesDtoJoueure> res = new ArrayList<>();
        for (Joueurs j : joueres) {
            try {
                Equipe equipe = reqEquipesClient.getEquipeByid(j.getIdEquipe());
                j.setEquipe(equipe);
            } catch (Exception e) {
                System.err.println("Filiere pas existe " + j.getIdEquipe());
                j.setEquipe(null);
            }
            ResponcesDtoJoueure resDto = joueureMapper.toDto(j);
            res.add(resDto);


        }
        return res;
    }

    public void deleteJoueu(Integer id) {
        repositoryJoueure.deleteById(id);
    }

    public ResponcesDtoJoueure updateJoueu(RequestDtoJoueure reqJ, Integer id) {
        Joueurs jouere = repositoryJoueure.findById(id).orElse(null);
        Joueurs newJouere = joueureMapper.toEntity(reqJ);

        if (newJouere.getNom() != null) {
            jouere.setNom(newJouere.getNom());
        }
        if (newJouere.getIdEquipe() != null) {
            jouere.setIdEquipe(newJouere.getIdEquipe());
        }
        if (newJouere.getPosition() != null) {
            jouere.setPosition(newJouere.getPosition());
        }

        Joueurs savedJouere = repositoryJoueure.save(jouere);
        return joueureMapper.toDto(savedJouere);
    }

    public ResponcesDtoJoueure gettopScor() {
        Joueurs topJouere = repositoryJoueure.findTopByOrderByButsDesc();
        if (topJouere == null) {
            return null;
        }
        topJouere.setEquipe(reqEquipesClient.getEquipeByid(topJouere.getIdEquipe()));
        return joueureMapper.toDto(topJouere);
    }

    public Integer getTotalesScor() {
        return repositoryJoueure.sumAllGoals();
    }
    public Integer getTotaleSalaire(){
        return repositoryJoueure.sumAllSallaire();
    }

    public List<ResponcesDtoJoueure> getPlayersOrderedByGoalsDesc() {
        List<Joueurs> joueres = repositoryJoueure.findAllByOrderByButsDesc();
        List<ResponcesDtoJoueure> res = new ArrayList<>();
        for (Joueurs j : joueres) {
            j.setEquipe(reqEquipesClient.getEquipeByid(j.getIdEquipe()));
            res.add(joueureMapper.toDto(j));
        }
        return res;
    }

    public ResponcesDtoJoueure updateGoals(Integer id, RequestDtoJoueure reqJ) {
        Joueurs jouere = repositoryJoueure.findById(id).orElse(null);
        jouere.setButs(jouere.getButs() + reqJ.getNombreDeBut());
        Joueurs savedJouere = repositoryJoueure.save(jouere);
        savedJouere.setEquipe(reqEquipesClient.getEquipeByid(savedJouere.getIdEquipe()));
        return joueureMapper.toDto(savedJouere);
    }
}
