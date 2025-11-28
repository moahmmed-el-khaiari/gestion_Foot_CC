package ma.simo.gestion_joueure.Web;

import ma.simo.gestion_joueure.Dto.RequestDtoJoueure;
import ma.simo.gestion_joueure.Dto.ResponcesDtoJoueure;
import ma.simo.gestion_joueure.Services.ServicesJoueure;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/v1/joueures")
public class Api {

    private ServicesJoueure servicesJoueure;

    public Api(ServicesJoueure servicesJoueure) {
        this.servicesJoueure = servicesJoueure;
    }

    @PostMapping
    public ResponseEntity<ResponcesDtoJoueure> addJ(@RequestBody RequestDtoJoueure reqJ)
    {
        ResponcesDtoJoueure responseDtoJoueure = servicesJoueure.addJoueu(reqJ);
        return ResponseEntity.ok(responseDtoJoueure);
    }
    @GetMapping
    public ResponseEntity<List<ResponcesDtoJoueure>> getAllJou(){
        List<ResponcesDtoJoueure> responseDtoJoueures = servicesJoueure.getAllJoueu();
        return ResponseEntity.ok(responseDtoJoueures);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ResponcesDtoJoueure> getJByid(@PathVariable int id){
        ResponcesDtoJoueure responseDtoJoueure = servicesJoueure.getJoueu(id);
        return ResponseEntity.ok(responseDtoJoueure);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        servicesJoueure.deleteJoueu(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<ResponcesDtoJoueure> updateJ(@PathVariable int id, @RequestBody RequestDtoJoueure reqJ){
        ResponcesDtoJoueure responseDtoJoueure = servicesJoueure.updateJoueu(reqJ, id);
        return ResponseEntity.ok(responseDtoJoueure);
    }

    @PatchMapping("/{id}/goals")
    public ResponseEntity<ResponcesDtoJoueure> updateGoals(@PathVariable int id, @RequestBody RequestDtoJoueure reqJ){
        ResponcesDtoJoueure responseDtoJoueure = servicesJoueure.updateGoals(id , reqJ);
        return ResponseEntity.ok(responseDtoJoueure);
    }
    @GetMapping("/top-score")
    public ResponseEntity<ResponcesDtoJoueure> gettopplayer(){
        ResponcesDtoJoueure responseDtoJoueure = servicesJoueure.gettopScor();
        return ResponseEntity.ok(responseDtoJoueure);
    }
    @GetMapping("/order-by-goals")
    public ResponseEntity<List <ResponcesDtoJoueure>> GetJ_Dec(){
        List<ResponcesDtoJoueure> responseDtoJoueures = servicesJoueure.getPlayersOrderedByGoalsDesc();
        return ResponseEntity.ok(responseDtoJoueures);
    }
    @GetMapping("/totale-goals")
    public ResponseEntity<Integer> GettotalSc(){
        return ResponseEntity.ok(servicesJoueure.getTotalesScor());
    }
    @GetMapping("/Totale_salaire")
    public ResponseEntity<Integer> GetJ_Salaire(){
        return ResponseEntity.ok(servicesJoueure.getTotaleSalaire());
    }

}
