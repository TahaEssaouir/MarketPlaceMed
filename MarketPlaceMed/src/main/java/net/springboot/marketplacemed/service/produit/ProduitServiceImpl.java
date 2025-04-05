package net.springboot.marketplacemed.service.produit;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.ProduitException;
import net.springboot.marketplacemed.dao.entities.Produit;
import net.springboot.marketplacemed.dao.entities.Utilisateur;
import net.springboot.marketplacemed.dao.repository.ProduitRepository;
import net.springboot.marketplacemed.service.utilisateur.CustomeUserDetailsImpl;
import net.springboot.marketplacemed.siging.request.CreateProduitRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Transactional
public class ProduitServiceImpl implements ProduitService {

    private ProduitRepository produitRepository;
    private CustomeUserDetailsImpl customeUserDetailsImpl;


    @Override
    public Produit createProduit(CreateProduitRequest req) {
        // Récupérer l'utilisateur actuel (celui qui est connecté)
        Utilisateur utilisateur = customeUserDetailsImpl.getCurrentUtilisateur();

        // Créer un nouveau produit à partir des données du requête
        Produit produit = Produit.builder()
                .titre(req.getTitre())
                .description(req.getDescription())
                .prix(req.getPrix())
                .quantite(req.getQuantite())
                .image(req.getImage())
                .utilisateur(utilisateur) // L'utilisateur associé au produit
                .build();

        // Sauvegarder le produit dans la base de données
        return produitRepository.save(produit);
    }

    @Override
    public String deleteProduit(Long id) throws ProduitException {
        Optional<Produit> produit = produitRepository.findById(id);
        if (produit.isPresent()) {
            produitRepository.delete(produit.get());
            return "Produit supprimé avec succès";
        } else {
            throw new ProduitException("Produit introuvable");
        }
    }

    @Override
    public Produit updateProduit(Long id, Produit produit) throws ProduitException {
        Optional<Produit> existingProduit = produitRepository.findById(id);
        if (existingProduit.isPresent()) {
            Produit produitToUpdate = existingProduit.get();
            produitToUpdate.setTitre(produit.getTitre());
            produitToUpdate.setDescription(produit.getDescription());
            produitToUpdate.setPrix(produit.getPrix());
            produitToUpdate.setQuantite(produit.getQuantite());
            produitToUpdate.setImage(produit.getImage());

            return produitRepository.save(produitToUpdate);
        } else {
            throw new ProduitException("Produit introuvable");
        }
    }

    @Override
    public Produit findProduitByTitre(String titre) throws ProduitException {
        return produitRepository.findProduitByTitre(titre).orElseThrow(() -> new ProduitException("Produit introuvable"));
    }

    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

//    @Override
//    public List<Produit> findProduitByCategory(String category) {
//        // Implémentez la logique de filtrage des produits par catégorie
//        return produitRepository.findAll().stream()
//                .filter(produit -> produit.getCategorie().equalsIgnoreCase(category))
//                .toList();
//    }

}