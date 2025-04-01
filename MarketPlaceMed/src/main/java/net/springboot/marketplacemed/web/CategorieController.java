package net.springboot.marketplacemed.web;


import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.CategorieException;
import net.springboot.marketplacemed.constants.CommandeException;
import net.springboot.marketplacemed.dao.entities.Categorie;
import net.springboot.marketplacemed.dao.entities.Commande;
import net.springboot.marketplacemed.service.Categorie.CategorieService;
import net.springboot.marketplacemed.siging.request.CreateCategorieRequest;
import net.springboot.marketplacemed.siging.request.CreateCommandeRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Categorie")
@AllArgsConstructor
public class CategorieController {

    private final CategorieService categorieService;

    @PostMapping("/create")
    public ResponseEntity<Categorie> createCategorie(@RequestBody CreateCategorieRequest request) {
        return ResponseEntity.ok(categorieService.createCategorie(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategorie(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(categorieService.deleteCategorie(id));
        } catch (CategorieException e)  {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategorie(@PathVariable Long id, @RequestBody Categorie categorie) {
        try {
            return ResponseEntity.ok(categorieService.updateCategorie(id, categorie));
        } catch (CategorieException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCommandeById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(categorieService.getCategorieById(id));
        } catch (CategorieException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Categorie>> getAllCategorie() {
        return ResponseEntity.ok(categorieService.getAllCategorie());
    }
}

