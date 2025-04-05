
package net.springboot.marketplacemed.web;


import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.CommandeException;
import net.springboot.marketplacemed.dao.entities.Commande;
import net.springboot.marketplacemed.service.Commande.CommandeService;
import net.springboot.marketplacemed.siging.request.CreateCommandeRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Commandes")
@AllArgsConstructor
public class CommandeController {

    private final CommandeService commandeService;

    @PostMapping("/create")
    public ResponseEntity<Commande> createCommande(@RequestBody CreateCommandeRequest request) {
        return ResponseEntity.ok(commandeService.createCommande(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCommande(@PathVariable Long id) {
        try {
            String message = commandeService.deleteCommande(id);
            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (CommandeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCommande(@PathVariable Long id, @RequestBody Commande commande) {
        try {
            return ResponseEntity.ok(commandeService.updateCommande(id, commande));
        } catch (CommandeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{nomCommande}")
    public ResponseEntity<?> findCommandeByNom(@PathVariable String nomCommande) {
        try {
            return ResponseEntity.ok(commandeService.findCommandeByNom(nomCommande));
        } catch (CommandeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Commande>> getAllCommandes() {
        return ResponseEntity.ok(commandeService.getAllCommande());
    }
}
