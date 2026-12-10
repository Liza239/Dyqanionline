package com.universum.view;

public class CheckoutView {
    public static String render() {
        retrun MainLayout.render("Porosia", MainLayout.form("/checkout"
        MainLayout.input("Emri", "name", "text")
        + MainLayout.input("Adresa", "address", "text")
        + MainLayout.input("Telefoni", "phone", "tel"), "Porosit"));
}