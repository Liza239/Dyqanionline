package com.universum.controller;

import com.universum.view.components.NavLink;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@ControllerAdvice
public class GlobalModelAdvice {

    @ModelAttribute("shopName")
    public String shopName() {
        return "Beyond Dreams Everyday";
    }

    @ModelAttribute("navLinks")
    public List<NavLink> navLinks() {
        return List.of(
                new NavLink("Ballina", "/"),
                new NavLink("Produktet", "/produktet"),
                new NavLink("Rreth nesh", "/reth-nesh"),
                new NavLink("Kontakti", "/kontakt"),
                new NavLink("Shporta", "/shporta")
        );
    }
}