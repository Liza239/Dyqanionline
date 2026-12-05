package com.universum;

import com.universum.model.Clothing;
import com.universum.model.Customer;
import com.universum.model.Footwear;
import com.universum.model.Product;
import com.universum.model.Order;

public class Main {

    public static void main(String[] args) {
        System.out.println("--- Dyqani Online për veshje - Benerta, Deliza dhe Eulina ---");

       Product bluze = new Clothing(
               1, "Polo", "Bluze pambuku",
               19.99, 10, "M", "Blu");

       Product kepuce = new Footwear(
               2, "Sneakers", "Atlete sportive",
               59.99, 5, 42);

       Product[] products = {bluze, kepuce};

       for (Product p : products) {
           System.out.println(p);
       }

       Customer klienti = new Customer(
               1, "Arben Krasniqi",
               "Arben@email.com", "Prishtine");

       klienti.getCart().addProducts(bluze, 2);
       klienti.getCart().addProduct(kepuce, 1);

       System.out.println(
               "Totali i shportes: " +
               klienti.getCart().getTotal());

       Order porosia = klienti.placeOrder(100);

       System.out.println(porosia);

       System.out.println(
               "Stoku i bluzses pas porosise: " +
               bluze.getStock());
    }
}
