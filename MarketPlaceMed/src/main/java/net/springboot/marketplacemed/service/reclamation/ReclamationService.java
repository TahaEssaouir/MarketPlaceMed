package net.springboot.marketplacemed.service.reclamation;

import net.springboot.marketplacemed.constants.ReclamationException;
import net.springboot.marketplacemed.dao.entities.Reclamation;
import net.springboot.marketplacemed.siging.request.CreateReclamationRequest;

import java.util.List;

public interface ReclamationService {

    public Reclamation createReclamation(CreateReclamationRequest reqq);

    public String deleteReclamation(Long id) throws ReclamationException;

    public Reclamation updateReclamation(Long id, Reclamation reclamation) throws ReclamationException;

    public Reclamation findReclamationById(Long id) throws ReclamationException;

    public List<Reclamation> getAllReclamation();

}
