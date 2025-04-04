package net.springboot.marketplacemed.service.avis;

import net.springboot.marketplacemed.constants.AvisException;
import net.springboot.marketplacemed.dao.entities.Avis;
import net.springboot.marketplacemed.siging.request.CreateAvisRequest;

import java.util.List;

public interface AvisService {

    public Avis createAvis(CreateAvisRequest req);

    public String deleteAvis(Long id)throws AvisException;

    public Avis updateAvis(Long id ,Avis avis) throws AvisException;

    public Avis getAvisById(Long id) throws AvisException;

    public List<Avis> getAllAvis();
}
