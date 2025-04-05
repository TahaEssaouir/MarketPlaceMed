package net.springboot.marketplacemed.web;


import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.CategorieException;
import net.springboot.marketplacemed.dao.entities.Categorie;
import net.springboot.marketplacemed.service.Categorie.CategorieService;
import net.springboot.marketplacemed.siging.request.CreateCategorieRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Categorie")
@AllArgsConstructor
public class CategorieController {

    private  CategorieService categorieService;

    @PostMapping
    public ResponseEntity<Categorie> createCategorie(@RequestBody CreateCategorieRequest request) {
        return ResponseEntity.ok(categorieService.createCategorie(request));
    }

    @DeleteMapping("/{nonCategorie}")
    public ResponseEntity<String> deleteCategorie(@PathVariable String nonCategorie) {
        try {
            return ResponseEntity.ok(categorieService.deleteCategorie(nonCategorie));
        } catch (CategorieException e)  {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{nonCategorie}")
    public ResponseEntity<?> updateCategorie(@PathVariable String nonCategorie, @RequestBody Categorie categorie) {
        try {
            return ResponseEntity.ok(categorieService.updateCategorie(nonCategorie, categorie));
        } catch (CategorieException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{nonCategorie}")
    public ResponseEntity<?> getCategorieBynonCategorie(@PathVariable String nonCategorie) {
        try {
            return ResponseEntity.ok(categorieService.getCategorieBynonCategorie(nonCategorie));
        } catch (CategorieException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Categorie>> getAllCategorie() {
        return ResponseEntity.ok(categorieService.getAllCategorie());
    }
}

