package net.springboot.marketplacemed.command;

import lombok.Getter;
import lombok.Setter;
import net.springboot.marketplacemed.core.Validatable;
import net.springboot.marketplacemed.enums.Role;
import static net.springboot.marketplacemed.constants.RegexExpressions.EMAIL;
import static net.springboot.marketplacemed.util.Assert.assertNotNull;
import static net.springboot.marketplacemed.util.Assert.assertRegex;

@Getter @Setter
public class UtilisateurCommand implements Validatable {
    private String nom;
    private String prenom;
    private String email;
    private String password;
    private String phone;
    private Role role;

    public void validate() throws Exception {
        assertNotNull(nom);
        assertNotNull(prenom);
        assertNotNull(password);
        assertNotNull(role);
        assertNotNull(phone);
        assertRegex(email, EMAIL);
    }


//    public String getNom() {
//        return nom;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public Role getRole() {
//        return role;
//    }


}
