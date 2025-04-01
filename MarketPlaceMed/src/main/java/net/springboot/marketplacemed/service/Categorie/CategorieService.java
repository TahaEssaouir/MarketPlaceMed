package net.springboot.marketplacemed.service.Categorie;

import net.springboot.marketplacemed.constants.CategorieException;
import net.springboot.marketplacemed.dao.entities.Categorie;
import net.springboot.marketplacemed.siging.request.CreateCategorieRequest;

import java.util.List;

public interface CategorieService {

    public Categorie createCategorie(CreateCategorieRequest req);

     public String deleteCategorie(Long id)throws CategorieException;

    public Categorie updateCategorie(Long id ,Categorie categorie) throws CategorieException;

    public Categorie getCategorieById(Long id) throws CategorieException;

    public List<Categorie> getAllCategorie();
}
