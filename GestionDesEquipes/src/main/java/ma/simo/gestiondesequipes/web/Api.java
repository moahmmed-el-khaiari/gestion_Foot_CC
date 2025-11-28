package ma.simo.gestiondesequipes.web;

import ma.simo.gestiondesequipes.Dto.RequestDtoEquipe;
import ma.simo.gestiondesequipes.Dto.ResponceDtoEquipe;
import ma.simo.gestiondesequipes.Services.ServicesEquipes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/equipes")
public class Api {
    private ServicesEquipes servicesEquipes;

    public Api(ServicesEquipes servicesEquipes) {
        this.servicesEquipes = servicesEquipes;
    }

    @PostMapping
    public ResponseEntity<ResponceDtoEquipe> addEquipe(@RequestBody RequestDtoEquipe requestDto) {
        ResponceDtoEquipe responseDtoEquipe = servicesEquipes.createEquipe(requestDto);
        return ResponseEntity.ok(responseDtoEquipe);
    }
    @GetMapping
    public ResponseEntity<List<ResponceDtoEquipe>> getAllEquipes() {
        List<ResponceDtoEquipe> responceDtoEquipeList = servicesEquipes.getAllEquipe();
        return ResponseEntity.ok(responceDtoEquipeList);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ResponceDtoEquipe> getEquipe(@PathVariable int id) {
        ResponceDtoEquipe responseDtoEquipe = servicesEquipes.getEquipeById(id);
        return ResponseEntity.ok(responseDtoEquipe);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponceDtoEquipe> deleteEquipe(@PathVariable int id) {
      servicesEquipes.deleteequipe(id);
      return ResponseEntity.ok().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<ResponceDtoEquipe> updateEquipe(@PathVariable int id, @RequestBody RequestDtoEquipe requestDto) {
        ResponceDtoEquipe responceDtoEquipe= servicesEquipes.update(id , requestDto);
        return ResponseEntity.ok(responceDtoEquipe);
    }
}
