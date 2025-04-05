
package net.springboot.marketplacemed.service.Commande;

import net.springboot.marketplacemed.constants.CommandeException;
import net.springboot.marketplacemed.dao.entities.Commande;
import net.springboot.marketplacemed.dao.entities.Reclamation;
import net.springboot.marketplacemed.siging.request.CreateCommandeRequest;
import java.util.List;

public interface CommandeService {

    public Commande createCommande(CreateCommandeRequest req);

    public String deleteCommande(Long id) throws CommandeException;

    public Commande updateCommande(Long id, Commande commande) throws CommandeException;

    public Commande findCommandeByNom(String nomCommande) throws CommandeException;

    public List<Commande> getAllCommande();


}
