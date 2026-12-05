package com.universum.controller;

import org.springframework.sterotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class HomeController {

    // Përkohesisht të dhëna provë. me vone i marrim nga productservice/ baza e te dhenave
    public record ProductKarte(String emri, double cmimi) { }

    @GetMapping("/")
    public String ballina(Model model) {
        model.addAttribute("titulli", "Veshje të reja për sezonin dimëror");
        model.addAttribute("nëntitulli", "Zbulo koleksionin tonë dhe porosit nga kudo.");
        model.addAttribute("Produktet", List.of(
                new ProduktKarte("Xhaketë dimri", 49.99),
                new ProductKarte("Xhamper", 19.99),
                new ProductKarte("Pantolla", 19.99)
        ));
        return "home";    //kërkon templates/home.html
    }
}