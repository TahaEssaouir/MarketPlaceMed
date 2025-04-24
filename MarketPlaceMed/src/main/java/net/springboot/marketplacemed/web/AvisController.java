package net.springboot.marketplacemed.web;

import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.AvisException;
import net.springboot.marketplacemed.dao.entities.Avis;
import net.springboot.marketplacemed.service.avis.AvisService;
import net.springboot.marketplacemed.siging.request.CreateAvisRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class AvisController {

    @Autowired
    private AvisService avisService;

    @PostMapping("/{utilisateurID}/avis")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'FOURNISSEUR')")
    public ResponseEntity<Avis> createAvis(@PathVariable Long utilisateurID,@RequestBody Avis avis){
        return ResponseEntity.ok(avisService.createAvis(utilisateurID,avis));
    }

//    @PostMapping("/add")
//    public ResponseEntity<Avis> createAvis(@RequestBody CreateAvisRequest request) {
//        return ResponseEntity.ok(avisService.createAvis(request));
//    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<String> deleteAvis(@PathVariable Long id) {
//        try {
//            return ResponseEntity.ok(avisService.deleteAvis(id));
//        } catch (AvisException e)  {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<?> updateAvis(@PathVariable Long id, @RequestBody Avis avis) {
//        try {
//            return ResponseEntity.ok(avisService.updateAvis(id,avis));
//        } catch (AvisException e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<?> getAvisById(@PathVariable Long id) {
//        try {
//            return ResponseEntity.ok(avisService.getAvisById(id));
//        } catch (AvisException e) {
//            return ResponseEntity.badRequest().body(e.getMessage());
//        }
//    }
//
//    @GetMapping("/all")
//    public ResponseEntity<List<Avis>> getAllAvis() {
//        return ResponseEntity.ok(avisService.getAllAvis());
//    }
}
