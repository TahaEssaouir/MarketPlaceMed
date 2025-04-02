package net.springboot.marketplacemed.service.utilisateur;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.dao.entities.Utilisateur;
import net.springboot.marketplacemed.dao.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;


@Service
@AllArgsConstructor
@Transactional
public class CustomeUserDetailsImpl implements UserDetailsService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

//    public CustomeUserDetailsImpl(UtilisateurRepository utilisateurRepository) {
//        this.utilisateurRepository = utilisateurRepository;
//    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(username);

        if(utilisateur==null){
            throw new UsernameNotFoundException("user not found"+username);
        }
        List<GrantedAuthority> authorities = new ArrayList<>(); ;
        return new org.springframework.security.core.userdetails.User(utilisateur.getEmail(), utilisateur.getPassword(), authorities);
    }


    public Utilisateur getCurrentUtilisateur() {
        // Récupérer l'objet Authentication du contexte de sécurité
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getName() == null) {
            throw new RuntimeException("Utilisateur non authentifié");
        }

        // Récupérer l'utilisateur à partir de l'email (username)
        return utilisateurRepository.findByEmail(authentication.getName()); // Assurez-vous que l'email est bien utilisé
    }


}
