package com.universum.controller;

import com.universum.view.*;
import com.universum.view.components.ProductCard;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PageController {

    private final List<ProductCard.Item> items = List.of(
            new ProductCard.Item(1, "Maicë", 9.99, "M", "e bardhë"),
            new ProductCard.Item(2, "Duks", 24.50, "L", "i zi")
    );

    @GetMapping("/produktet")
    public String catalog() {
        return CatalogView.render(items);
    }

    @GetMapping("/shporta")
    public String cart() {
        return CartView.render(List.of());
    }

    @GetMapping("/checkout")
    public String checkout() {
        return CheckoutView.render();
    }

    @GetMapping("/login")
    public String login() {
        return LoginView.render();
    }

    @GetMapping("/signup")
    public String signup() {
        return SignUpView.render();
    }
}
