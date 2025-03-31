package net.springboot.marketplacemed.service.utilisateur;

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
public class CustomeUserDetailsImpl implements UserDetailsService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    public CustomeUserDetailsImpl(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(username);

        if(utilisateur==null){
            throw new UsernameNotFoundException("user not found"+username);
        }
        List<GrantedAuthority> authorities = new ArrayList<>(); ;
        return new org.springframework.security.core.userdetails.User(utilisateur.getEmail(), utilisateur.getPassword(), authorities);
    }


    // Récupérer l'utilisateur actuellement connecté
    public Utilisateur getCurrentUtilisateur() {
        // Récupérer l'objet Authentication du contexte de sécurité
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        // Si l'utilisateur est authentifié, obtenir son email
        String username = authentication.getName(); // Ou ((User) authentication.getPrincipal()).getUsername();

        // Récupérer l'utilisateur depuis la base de données à l'aide de l'email
        return utilisateurRepository.findByEmail(username);
    }
}
