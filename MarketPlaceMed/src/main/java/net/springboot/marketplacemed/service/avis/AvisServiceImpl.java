package net.springboot.marketplacemed.service.avis;

import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.AvisException;
import net.springboot.marketplacemed.constants.NotificationException;
import net.springboot.marketplacemed.dao.entities.Avis;
import net.springboot.marketplacemed.dao.entities.Notification;
import net.springboot.marketplacemed.dao.entities.Utilisateur;
import net.springboot.marketplacemed.dao.repository.AvisRepository;
import net.springboot.marketplacemed.dao.repository.UtilisateurRepository;
import net.springboot.marketplacemed.siging.request.CreateAvisRequest;
import net.springboot.marketplacemed.siging.request.CreateNotificationRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AvisServiceImpl implements AvisService{

    private UtilisateurRepository utilisateurRepository;
    private AvisRepository avisRepository;


    public Avis createAvis(Long utilisateurID, Avis avis) {
        Optional<Utilisateur> utilisateurOptional = utilisateurRepository.findById(utilisateurID);
      if (utilisateurOptional.isPresent()) {
          Utilisateur utilisateur = utilisateurOptional.get();
        avis.setUtilisateur(utilisateur);
        return avisRepository.save(avis);
      }else{
        throw new RuntimeException("Utilisateur not found" + utilisateurID);
      }
      }
    }


//    @Override
//    public Avis createAvis(CreateAvisRequest req) {
//        Avis avis = Avis.builder()
//                .note(req.getNote())
//                .commantaire(req.getCommantaire())
//                .dateAvis(req.getDateAvis())
//                .build();
//        return avisRepository.save(avis);
//    }

//    @Override
//    public String deleteAvis(Long id)throws AvisException {
//        if(!avisRepository.existsById(id)){
//            throw new AvisException("Avis avec ID" + id + " n'existe pas");
//        }
//        avisRepository.deleteById(id);
//        return "Avis supprimée avec succès";
//    }
//
//    @Override
//    public Avis updateAvis(Long id, Avis avis) throws AvisException {
//        Optional<Avis> existingAvis = avisRepository.findById(id);
//        if (existingAvis.isEmpty()) {
//            throw new AvisException("Avis avec ID " + id + " n'existe pas.");
//        }
//        avis.setId(id);
//        return avisRepository.save(avis);
//    }
//
//    @Override
//    public Avis getAvisById(Long id) throws AvisException {
//        return avisRepository.findById(id)
//                .orElseThrow(() -> new AvisException("Avis avec ID " + id + " n'existe pas."));
//    }
//
//    @Override
//    public List<Avis> getAllAvis() {
//        return avisRepository.findAll();
//    }

//}
