package ma.simo.gestiondesequipes.Repository;

import ma.simo.gestiondesequipes.Enitites.Equipes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryEquipe extends JpaRepository<Equipes, Integer> {
}
