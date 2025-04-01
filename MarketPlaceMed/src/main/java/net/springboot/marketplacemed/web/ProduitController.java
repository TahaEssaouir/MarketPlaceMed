package net.springboot.marketplacemed.web;

import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.ProduitException;
import net.springboot.marketplacemed.dao.entities.Produit;
import net.springboot.marketplacemed.service.produit.ProduitService;
import net.springboot.marketplacemed.siging.request.CreateProduitRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produits")
@AllArgsConstructor
public class ProduitController {

    private final ProduitService produitService;

    @PostMapping
    public ResponseEntity<Produit> createProduit(@RequestBody CreateProduitRequest createProduitRequest) {
        // Créer un produit et le sauvegarder
        Produit produit = produitService.createProduit(createProduitRequest);
        // Retourner le produit avec un statut 201 (créé)
        return ResponseEntity.status(HttpStatus.CREATED).body(produit);
    }



    // Endpoint pour récupérer tous les produits
    @GetMapping("/getAllProduits")
    public ResponseEntity<List<Produit>> getAllProduits() {
        List<Produit> produits = produitService.getAllProduits();
        return new ResponseEntity<>(produits, HttpStatus.OK);
    }

    // Endpoint pour récupérer un produit par son ID
    @GetMapping("/Get/{id}")
    public ResponseEntity<Produit> getProduitById(@PathVariable Long id) {
        try {
            Produit produit = produitService.findProduitById(id);
            return new ResponseEntity<>(produit, HttpStatus.OK);
        } catch (ProduitException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint pour mettre à jour un produit
    @PutMapping("/updateProduit/{id}")
    public ResponseEntity<Produit> updateProduit(@PathVariable Long id, @RequestBody Produit produit) {
        try {
            Produit updatedProduit = produitService.updateProduit(id, produit);
            return new ResponseEntity<>(updatedProduit, HttpStatus.OK);
        } catch (ProduitException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint pour supprimer un produit
    @DeleteMapping("/deleteProduit/{id}")
    public ResponseEntity<String> deleteProduit(@PathVariable Long id) {
        try {
            String message = produitService.deleteProduit(id);
            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (ProduitException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}