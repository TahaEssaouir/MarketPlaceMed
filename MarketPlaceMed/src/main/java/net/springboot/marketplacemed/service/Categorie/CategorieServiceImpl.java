package net.springboot.marketplacemed.service.Categorie;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.CategorieException;
import net.springboot.marketplacemed.dao.entities.Categorie;
import net.springboot.marketplacemed.dao.repository.CategorieRepository;
import net.springboot.marketplacemed.siging.request.CreateCategorieRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CategorieServiceImpl implements CategorieService{

    private  CategorieRepository categorieRepository;

    @Override
    public Categorie createCategorie(CreateCategorieRequest req) {
        Categorie categorie = Categorie.builder()
                .nonCategorie(req.getNomCat())
                .build();
            return categorieRepository.save(categorie);
    }

    @Override
    @Transactional
    public String deleteCategorie(String nonCategorie)throws CategorieException{
        if(!categorieRepository.existsBynonCategorie(nonCategorie)){
            throw new CategorieException("Categorie avec ID" + nonCategorie + " n'existe pas");
        }
        categorieRepository.deleteBynonCategorie(nonCategorie);
        return "Categorie supprimée avec succès";
    }

    @Override
    @Transactional
    public Categorie updateCategorie(String nonCategorie, Categorie categorie) throws CategorieException {
        Optional<Categorie> existingCategorie = categorieRepository.findBynonCategorie(nonCategorie);
        if (existingCategorie.isEmpty()) {
            throw new CategorieException("Categorie avec ID " + nonCategorie + " n'existe pas.");
        }
        categorie.setNonCategorie(nonCategorie);
        return categorieRepository.save(categorie);
    }


    @Override
    public Categorie getCategorieBynonCategorie(String nonCategorie) throws CategorieException {
        return categorieRepository.getCategorieBynonCategorie(nonCategorie)
                .orElseThrow(() -> new CategorieException("Categorie avec ID " + nonCategorie + " n'existe pas."));
    }

    @Override
    public List<Categorie> getAllCategorie() {
        return (List<Categorie>) categorieRepository.findAll();
    }

}
