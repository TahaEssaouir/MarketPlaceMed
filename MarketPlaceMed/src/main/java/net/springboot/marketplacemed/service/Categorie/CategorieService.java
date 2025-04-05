package net.springboot.marketplacemed.service.Categorie;

import net.springboot.marketplacemed.constants.CategorieException;
import net.springboot.marketplacemed.dao.entities.Categorie;
import net.springboot.marketplacemed.siging.request.CreateCategorieRequest;

import java.util.List;

public interface CategorieService {

    public Categorie createCategorie(CreateCategorieRequest req);

     public String deleteCategorie(String nonCategorie)throws CategorieException;

    public Categorie updateCategorie(String nonCategorie ,Categorie categorie) throws CategorieException;

    public Categorie getCategorieBynonCategorie(String nonCategorie) throws CategorieException;

    public List<Categorie> getAllCategorie();
}
