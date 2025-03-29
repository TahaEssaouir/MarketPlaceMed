package net.springboot.marketplacemed.web;

import net.springboot.marketplacemed.command.UtilisateurCommand;
import net.springboot.marketplacemed.config.JwtProvider;
import net.springboot.marketplacemed.dao.entities.Utilisateur;
import net.springboot.marketplacemed.dao.repository.UtilisateurRepository;
import net.springboot.marketplacemed.service.utilisateur.CustomeUserDetailsImpl;
import net.springboot.marketplacemed.siging.response.AuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UtilisateurRepository utilisateurRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private CustomeUserDetailsImpl customeUserDetails;

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<AuthResponse> handleException(Exception ex) {
        AuthResponse response = new AuthResponse();
        response.setMessage(ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> createUtilisateur(@RequestBody UtilisateurCommand utilisateurCommand) throws Exception {
        utilisateurCommand.validate();  // Valide l'utilisateur

        Utilisateur isUserExist = utilisateurRepository.findByEmail(utilisateurCommand.getEmail());
        if (isUserExist != null) {
            throw new Exception("Email already exists");
        }

        Utilisateur newUser = new Utilisateur();
        newUser.setEmail(utilisateurCommand.getEmail());
        newUser.setNom(utilisateurCommand.getNom());
        newUser.setPrenom(utilisateurCommand.getPrenom());
        newUser.setPhone(utilisateurCommand.getPhone());
        newUser.setPassword(passwordEncoder.encode(utilisateurCommand.getPassword()));
        newUser.setRole(utilisateurCommand.getRole());
        Utilisateur savedUser = utilisateurRepository.save(newUser);

        Authentication auth = new UsernamePasswordAuthenticationToken(newUser.getEmail(), newUser.getPassword());
        SecurityContextHolder.getContext().setAuthentication(auth);

        String jwt = JwtProvider.generateToken(auth);
        AuthResponse resp = new AuthResponse();
        resp.setMessage("Signup successful");
        resp.setJwt(jwt);
        return new ResponseEntity<>(resp, HttpStatus.CREATED);
    }
}

