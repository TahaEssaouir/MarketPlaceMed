package net.springboot.marketplacemed.service.Categorie;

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
    public String deleteCategorie(Long id)throws CategorieException{
        if(!categorieRepository.existsById(id)){
            throw new CategorieException("Categorie avec ID" + id + " n'existe pas");
        }
        categorieRepository.deleteById(id);
        return "Categorie supprimée avec succès";
    }

    @Override
    public Categorie updateCategorie(Long id, Categorie categorie) throws CategorieException {
        Optional<Categorie> existingCategorie = categorieRepository.findById(id);
        if (existingCategorie.isEmpty()) {
            throw new CategorieException("Categorie avec ID " + id + " n'existe pas.");
        }
        categorie.setId(id);
        return categorieRepository.save(categorie);
    }


    @Override
    public Categorie getCategorieById(Long id) throws CategorieException {
        return categorieRepository.findById(id)
                .orElseThrow(() -> new CategorieException("Categorie avec ID " + id + " n'existe pas."));
    }

    @Override
    public List<Categorie> getAllCategorie() {
        return (List<Categorie>) categorieRepository.findAll();
    }

}
