package com.universum.contoller;

import com.universum.model.NavLink;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import java.util.list;

@ContollerAdvice
public class GlobalModelAdvice {

    @ModelAttribute("shopName")
    public String shopname(){
        return "Dyqani Online";
    }

    @ModelAttribute("navLink")
    public List<NavLink> navLinks(){
        return List.of(
                new NavLink("Ballina", "/"),
                new NavLink("Produktet", "/produktet"),
                new NavLink("Reth nesh", "/reth-nesh"),
                new NavLink("Kontakti", "/kontakt"),
                new NavLink("Shporta", "/shporta")
        );
    };
};