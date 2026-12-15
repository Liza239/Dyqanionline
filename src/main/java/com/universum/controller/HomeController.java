package com.universum.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    public record ProduktKarte(String emri, double cmimi) {}

    @GetMapping("/")
    public String ballina(Model model) {

        model.addAttribute(
                "titulli",
                "Veshje të reja për sezonin dimëror"
        );

        model.addAttribute(
                "nentitulli",
                "Zbulo koleksionin tonë dhe porosit nga kudo."
        );

        model.addAttribute("produktet", List.of(
                new ProduktKarte("Xhaketë dimri", 49.99),
                new ProduktKarte("Xhup", 19.99),
                new ProduktKarte("Pantallona", 29.99)
        ));

        return "home";
    }
}
