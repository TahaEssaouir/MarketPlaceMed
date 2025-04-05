
package net.springboot.marketplacemed.service.Commande;

import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.CommandeException;
import net.springboot.marketplacemed.dao.entities.Commande;
import net.springboot.marketplacemed.dao.repository.CommandeRepository;
import net.springboot.marketplacemed.siging.request.CreateCommandeRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CommandeServiceImpl implements CommandeService {

    private  CommandeRepository commandeRepository;

    @Override
    public Commande createCommande(CreateCommandeRequest req) {
        Commande commande = Commande.builder()
                .nomCommande(req.getNomCom())
                .dateCommande(req.getDateCom())
                .Statut(req.getStatut())
                .build();
        return commandeRepository.save(commande);
    }

    @Override
    public String deleteCommande(Long id) throws CommandeException {
        Optional<Commande> commande = commandeRepository.findById(id);
        if (commande.isPresent()) {
            commandeRepository.delete(commande.get());
            return "Commande supprimé avec succès";
        }else {
            throw new CommandeException("Commande introuvable  ");

        }
    }

    @Override
    public Commande updateCommande(Long id, Commande commande) throws CommandeException {
        Optional<Commande> existingCommande = commandeRepository.findById(id);
        if (existingCommande.isEmpty()) {
            throw new CommandeException("Commande avec ID " + id + " n'existe pas.");
        }
        commande.setId(id);
        return commandeRepository.save(commande);
    }

    @Override
    public Commande findCommandeByNom(String nomCommande) throws CommandeException {
        return commandeRepository.findCommandeByNom(nomCommande)
                .orElseThrow(() -> new CommandeException("Commande avec ID " + nomCommande + " n'existe pas."));
    }

    @Override
    public List<Commande> getAllCommande() {
        return commandeRepository.findAll();
    }
}
