package org.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.entity.Cart;

import java.util.List;

@ApplicationScoped
public class CartRepository implements PanacheRepository<Cart> {
    public List<Cart> findCheckedOutOrders() {
        return find("checkedOut", true).list();
    }
}
