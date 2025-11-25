package org.dto;

public class CartItemDTO {
    private Long id;
    private Long coffeeUsageId;
    private String machine;
    private String description;
    private String produces;
    private int quantity;
    private double cost;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProduces() {
        return produces;
    }

    public void setProduces(String produces) {
        this.produces = produces;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCoffeeUsageId() {
        return coffeeUsageId;
    }

    public void setCoffeeUsageId(Long coffeeUsageId) {
        this.coffeeUsageId = coffeeUsageId;
    }

    public String getMachine() {
        return machine;
    }

    public void setMachine(String machine) {
        this.machine = machine;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }
}
