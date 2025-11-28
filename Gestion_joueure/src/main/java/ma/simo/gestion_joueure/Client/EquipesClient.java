package ma.simo.gestion_joueure.Client;

import ma.simo.gestion_joueure.Dto.Equipe;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "GestionDesEquipes",
        url = "https://localhost:8090/v1/equipes"
)
public interface EquipesClient {
    @GetMapping("/{id}")
    public Equipe getEquipeByid(@PathVariable("id") Integer id);
}
