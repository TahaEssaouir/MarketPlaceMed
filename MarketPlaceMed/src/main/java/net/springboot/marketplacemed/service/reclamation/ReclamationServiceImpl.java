package net.springboot.marketplacemed.service.reclamation;

import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.ReclamationException;
import net.springboot.marketplacemed.dao.entities.Reclamation;
import net.springboot.marketplacemed.dao.repository.ReclamationRepository;
import net.springboot.marketplacemed.siging.request.CreateReclamationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ReclamationServiceImpl implements ReclamationService {


    private final ReclamationRepository reclamationRepository;

    @Override
    public Reclamation createReclamation(CreateReclamationRequest reqq) {
        Reclamation reclamation = Reclamation.builder()
                .sujet(reqq.getSujet())
                .message(reqq.getMessage())
                .dateReclamation(reqq.getDateReclamation())
                .statutReclamation(reqq.getStatutReclamation())
                           .build();
        return reclamationRepository.save(reclamation);
    }

    @Override
    public String deleteReclamation(Long id)throws ReclamationException {
        if(!reclamationRepository.existsById(id)){
            throw new ReclamationException("Reclamation avec ID" + id + " n'existe pas");
        }
        reclamationRepository.deleteById(id);
        return "Reclamation supprimée avec succès";
    }

    @Override
    public Reclamation updateReclamation(Long id, Reclamation reclamation) throws ReclamationException {
        Optional<Reclamation> existingReclamation = reclamationRepository.findById(id);
        if (existingReclamation.isEmpty()) {
            throw new ReclamationException("Reclamation avec ID " + id + " n'existe pas.");
        }
        reclamation.setId(id);
        return reclamationRepository.save(reclamation);
    }


    @Override
    public Reclamation findReclamationById(Long id) throws ReclamationException {
        return reclamationRepository.findById(id)
                .orElseThrow(() -> new ReclamationException("Reclamation avec ID " + id + " n'existe pas."));
    }

    @Override
    public List<Reclamation> getAllReclamation() {
        return (List<Reclamation>) reclamationRepository.findAll();
    }

}

