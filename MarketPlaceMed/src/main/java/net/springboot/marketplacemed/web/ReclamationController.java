package net.springboot.marketplacemed.web;


import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.CategorieException;
import net.springboot.marketplacemed.constants.ReclamationException;
import net.springboot.marketplacemed.dao.entities.Categorie;
import net.springboot.marketplacemed.dao.entities.Reclamation;
import net.springboot.marketplacemed.service.reclamation.ReclamationService;
import net.springboot.marketplacemed.siging.request.CreateCategorieRequest;
import net.springboot.marketplacemed.siging.request.CreateReclamationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Reclamation")
@AllArgsConstructor
public class ReclamationController {


    private final ReclamationService reclamationService;


    @PostMapping
    public ResponseEntity<Reclamation> createReclamation(@RequestBody CreateReclamationRequest reqq) {
        return ResponseEntity.ok(reclamationService.createReclamation(reqq));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReclamation(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(reclamationService.deleteReclamation(id));
        } catch (ReclamationException e)  {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateReclamation(@PathVariable Long id, @RequestBody Reclamation reclamation) {
        try {
            return ResponseEntity.ok(reclamationService.updateReclamation(id, reclamation));
        } catch (ReclamationException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findReclamationById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(reclamationService.findReclamationById(id));
        } catch (ReclamationException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Reclamation>> getAllReclamation() {
        return ResponseEntity.ok(reclamationService.getAllReclamation());
    }

}


