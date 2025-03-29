package net.springboot.marketplacemed.command;

import net.springboot.marketplacemed.core.Validatable;
import net.springboot.marketplacemed.enums.Role;
import static net.springboot.marketplacemed.constants.RegexExpressions.EMAIL;
import static net.springboot.marketplacemed.util.Assert.assertNotNull;
import static net.springboot.marketplacemed.util.Assert.assertRegex;

public class UtilisateurCommand implements Validatable {
    private String nom;
    private String email;
    private String password;
    private String phone;
    private Role role;

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public Role getRole() {
        return role;
    }

    public void validate() throws Exception {
        assertNotNull(nom);
        assertNotNull(password);
        assertNotNull(role);
        assertNotNull(phone);
        assertRegex(email, EMAIL);
    }

}
