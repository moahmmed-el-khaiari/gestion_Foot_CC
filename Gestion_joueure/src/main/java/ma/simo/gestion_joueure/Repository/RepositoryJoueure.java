package ma.simo.gestion_joueure.Repository;

import ma.simo.gestion_joueure.Enities.Joueurs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RepositoryJoueure extends JpaRepository<Joueurs, Integer> {
 Joueurs findTopByOrderByButsDesc();

    @Query("SELECT SUM(j.Buts) FROM Joueurs j")
    Integer sumAllGoals();
    List<Joueurs> findAllByOrderByButsDesc();
    @Query("SELECT SUM(j.salaire) FROM Joueurs j")
    Integer sumAllSallaire();
}
