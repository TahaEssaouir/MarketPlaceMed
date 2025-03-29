package net.springboot.marketplacemed.service.produit;

import net.springboot.marketplacemed.dao.entities.Produit;
import net.springboot.marketplacemed.siging.request.CreateProduitRequest;

public interface ProduitService {
    public Produit createProduit(CreateProduitRequest req);
}
