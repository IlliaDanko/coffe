package org.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
public class CoffeeUsage extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String machine;
    private String description;
    private String produces;
    private double cost;
    private int quantity;
    private boolean available;

    public CoffeeUsage() {
    }

    public CoffeeUsage(String machine, String description, String produces, double cost, int quantity) {
        this.machine = machine;
        this.description = description;
        this.produces = produces;
        this.cost = cost;
        this.quantity = quantity;
        updateAvailability();
    }

    @PrePersist
    @PreUpdate
    public void updateAvailability() {
        this.available = this.quantity > 0;
    }

    public Long getId() {
        return id;
    }

    public String getMachine() {
        return machine;
    }

    public void setMachine(String machine) {
        this.machine = machine;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getCost() {
        return cost;
    }

    public String getProduces() {
        return produces;
    }

    public void setProduces(String produces) {
        this.produces = produces;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}