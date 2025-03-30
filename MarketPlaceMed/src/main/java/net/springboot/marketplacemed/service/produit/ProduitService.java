package net.springboot.marketplacemed.service.produit;

import net.springboot.marketplacemed.constants.ProduitException;
import net.springboot.marketplacemed.dao.entities.Produit;
import net.springboot.marketplacemed.siging.request.CreateProduitRequest;
import org.hibernate.query.Page;

import java.util.List;

public interface ProduitService {
    public Produit createProduit(CreateProduitRequest req);

    public String deleteProduit(Long id) throws ProduitException;

    public Produit updateProduit(Long id,Produit produit) throws ProduitException;

    public Produit findProduitById(Long id) throws ProduitException;

    public List<Produit> getAllProduits();

    public List<Produit> findProduitByCategory(String category) ;


//    public Page<Produit> getAllProduits(String category);

}
