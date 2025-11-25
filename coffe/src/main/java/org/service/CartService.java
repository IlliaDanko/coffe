package org.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.dto.CartDTO;
import org.dto.CartItemDTO;
import org.entity.Cart;
import org.entity.CartItem;
import org.entity.CoffeeUsage;
import org.repository.CartRepository;

import java.util.List;

@ApplicationScoped
public class CartService {

    @Inject
    CartRepository cartRepository;

    @Inject
    CoffeeUsageService coffeeUsageService;

    public Cart getCart(Long cartId) {
        return cartRepository.findById(cartId);
    }

    public CartDTO getCartWithTotal(Long cartId) {
        Cart cart = getCart(cartId);
        if (cart == null) {
            throw new NotFoundException("Cart not found");
        }

        CartDTO dto = new CartDTO();
        dto.setId(cart.getId());

        List<CartItemDTO> itemsDTO = cart.getItems().stream().map(item -> {
            CartItemDTO itemDTO = new CartItemDTO();
            itemDTO.setId(item.getId());
            itemDTO.setCoffeeUsageId(item.getCoffeeUsage().getId());
            itemDTO.setMachine(item.getCoffeeUsage().getMachine());
            itemDTO.setQuantity(item.getQuantity());
            itemDTO.setCost(item.getCoffeeUsage().getCost());
            return itemDTO;
        }).toList();

        dto.setItems(itemsDTO);

        double total = itemsDTO.stream()
                .mapToDouble(i -> i.getCost() * i.getQuantity())
                .sum();
        dto.setTotalCost(total);

        return dto;
    }

    @Transactional
    public Cart createCart() {
        Cart cart = new Cart();
        cartRepository.persist(cart);
        return cart;
    }

    @Transactional
    public void addItemToCart(Long cartId, Long coffeeUsageId, int quantity) {
        Cart cart = getCart(cartId);
        CoffeeUsage usage = coffeeUsageService.findById(coffeeUsageId);
        if (cart == null || usage == null) throw new NotFoundException();

        int currentInCartQuantity = 0;
        CartItem existingItem = cart.findItemById(coffeeUsageId);
        if (existingItem != null) {
            currentInCartQuantity = existingItem.getQuantity();
        }

        int availableQuantity = usage.getQuantity();

        if (currentInCartQuantity + quantity > availableQuantity) {
            throw new WebApplicationException(
                    Response.status(Response.Status.BAD_REQUEST)
                            .entity("Only " + (availableQuantity - currentInCartQuantity) + " items available")
                            .build());
        }

        if (existingItem != null) {
            existingItem.setQuantity(currentInCartQuantity + quantity);
        } else {
            CartItem newItem = new CartItem(usage, quantity);
            cart.addItem(newItem);
        }
    }


    @Transactional
    public void updateItemQuantity(Long cartId, Long itemId, int quantity) {
        Cart cart = getCart(cartId);
        CartItem item = cart.findItemById(itemId);
        if (item == null) throw new NotFoundException();
        item.setQuantity(quantity);
    }

    @Transactional
    public void removeItem(Long cartId, Long itemId) {
        Cart cart = getCart(cartId);
        CartItem item = cart.findItemById(itemId);
        if (item == null) throw new NotFoundException();
        cart.removeItem(item);
    }

    @Transactional
    public void clearCart(Long cartId) {
        Cart cart = getCart(cartId);
        cart.clearItems();
    }

    @Transactional
    public void checkout(Long cartId) {
        Cart cart = getCart(cartId);
        if (cart == null) throw new NotFoundException();

        for (CartItem item : cart.getItems()) {
            CoffeeUsage usage = item.getCoffeeUsage();
            int remainingQuantity = usage.getQuantity() - item.getQuantity();
            if (remainingQuantity < 0) {
                throw new IllegalStateException("Not enough quantity for product: " + usage.getMachine());
            }
            usage.setQuantity(remainingQuantity);
        }
        cart.setCheckedOut(true);
    }
}
