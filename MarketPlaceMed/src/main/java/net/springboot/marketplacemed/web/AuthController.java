package net.springboot.marketplacemed.web;

import net.springboot.marketplacemed.command.UtilisateurCommand;
import net.springboot.marketplacemed.config.JwtProvider;
import net.springboot.marketplacemed.dao.entities.Utilisateur;
import net.springboot.marketplacemed.dao.repository.UtilisateurRepository;
import net.springboot.marketplacemed.service.utilisateur.CustomeUserDetailsImpl;
import net.springboot.marketplacemed.siging.request.LoginRequest;
import net.springboot.marketplacemed.siging.response.AuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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
        resp.setJwt(jwt);
        resp.setMessage("signup successful");
        return new ResponseEntity<>(resp, HttpStatus.CREATED);
    }


    @PostMapping("/siging")
    public ResponseEntity<AuthResponse> siging(@RequestBody LoginRequest loginRequest ) {

        String username = loginRequest.getEmail();
        String password = loginRequest.getPassword();

        Authentication auth = authenticate(username,password);
        SecurityContextHolder.getContext().setAuthentication(auth);

        String jwt = JwtProvider.generateToken(auth);
        AuthResponse resp = new AuthResponse();
        resp.setJwt(jwt);
        resp.setMessage("signup successful");
        return new ResponseEntity<>(resp, HttpStatus.CREATED);
    }

    private Authentication authenticate(String username, String password) {

        UserDetails userDetails= customeUserDetails.loadUserByUsername(username);
        if (userDetails==null){
            throw new BadCredentialsException("Username not found");
        }
        if(!passwordEncoder.matches(password,userDetails.getPassword())){
            throw new BadCredentialsException("Wrong password");
        }
        return new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
    }

    // Endpoint pour obtenir les détails d'un utilisateur par ID
    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getUserById(@PathVariable Long id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id: " + id));
        return ResponseEntity.ok(utilisateur);
    }

    // Endpoint pour obtenir les détails d'un utilisateur par Email
    @GetMapping("/email/{email}")
    public ResponseEntity<Utilisateur> getUserByEmail(@PathVariable String email) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email);
        if (utilisateur == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with email: " + email);
        }
        return ResponseEntity.ok(utilisateur);
    }

}

