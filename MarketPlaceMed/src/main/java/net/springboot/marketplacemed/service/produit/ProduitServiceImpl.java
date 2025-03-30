package net.springboot.marketplacemed.service.produit;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.springboot.marketplacemed.constants.ProduitException;
import net.springboot.marketplacemed.dao.entities.Produit;
import net.springboot.marketplacemed.dao.repository.ProduitRepository;
import net.springboot.marketplacemed.service.utilisateur.CustomeUserDetailsImpl;
import net.springboot.marketplacemed.siging.request.CreateProduitRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor @NoArgsConstructor
public class ProduitServiceImpl implements ProduitService {

    private ProduitRepository produitRepository;
    private CustomeUserDetailsImpl customeUserDetailsImpl;

    @Override
    public Produit createProduit(CreateProduitRequest req) {
        return null;
    }

    @Override
    public String deleteProduit(Long id) throws ProduitException {
        return "";
    }

    @Override
    public Produit updateProduit(Long id, Produit produit) throws ProduitException {
        return null;
    }

    @Override
    public Produit findProduitById(Long id) throws ProduitException {
        return null;
    }

    @Override
    public List<Produit> getAllProduits() {
        return List.of();
    }

    @Override
    public List<Produit> findProduitByCategory(String category) {
        return List.of();
    }
}
