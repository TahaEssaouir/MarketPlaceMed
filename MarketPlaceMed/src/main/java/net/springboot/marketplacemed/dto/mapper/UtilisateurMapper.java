package net.springboot.marketplacemed.dto.mapper;

import net.springboot.marketplacemed.dao.entities.Utilisateur;
import net.springboot.marketplacemed.dto.UtilisateurDTO;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UtilisateurMapper {

    private ModelMapper modelMapper = new ModelMapper();

    public UtilisateurDTO toDTO(Utilisateur utilisateur) {
        return modelMapper.map(utilisateur, UtilisateurDTO.class);
    }
}
