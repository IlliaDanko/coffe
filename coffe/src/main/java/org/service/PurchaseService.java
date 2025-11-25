package org.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import org.entity.Cart;
import org.entity.CartItem;
import org.entity.CoffeeUsage;

@ApplicationScoped
public class PurchaseService {

    @Inject
    CartService cartService;

    @Inject
    CoffeeUsageService usageService;

    @Transactional
    public void checkout(Long cartId) {
        Cart cart = cartService.getCart(cartId);
        if (cart == null) throw new NotFoundException("Cart not found");

        for (CartItem item : cart.getItems()) {
            CoffeeUsage usage = usageService.findById(item.getCoffeeUsage().getId());
            if (usage.getQuantity() < item.getQuantity()) {
                throw new BadRequestException("Not enough quantity for product: " + usage.getMachine());
            }
        }

        for (CartItem item : cart.getItems()) {
            CoffeeUsage usage = usageService.findById(item.getCoffeeUsage().getId());
            usage.setQuantity(usage.getQuantity() - item.getQuantity());
        }

        cart.clearItems();
    }
}

