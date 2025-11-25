package org.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
public class CartItem extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private CoffeeUsage coffeeUsage;

    private int quantity;

    @ManyToOne
    private Cart cart;

    public CartItem() {
    }

    public CartItem(CoffeeUsage coffeeUsage, int quantity) {
        this.coffeeUsage = coffeeUsage;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public CoffeeUsage getCoffeeUsage() {
        return coffeeUsage;
    }

    public void setCoffeeUsage(CoffeeUsage coffeeUsage) {
        this.coffeeUsage = coffeeUsage;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }
}
