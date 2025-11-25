package org.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.dto.OrderDTO;
import org.dto.OrderItemDTO;
import org.entity.Cart;
import org.entity.CartItem;
import org.repository.CartRepository;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class OrderService {

    @Inject
    CartRepository cartRepository;

    public List<OrderDTO> getAllOrders() {
        List<Cart> carts = cartRepository.findCheckedOutOrders(); // только оформленные заказы
        List<OrderDTO> orders = new ArrayList<>();

        for (Cart cart : carts) {
            // тут уже нет нужды проверять checkedOut, он всегда true
            OrderDTO orderDTO = new OrderDTO();
            orderDTO.setId(cart.getId());

            List<OrderItemDTO> itemDTOs = new ArrayList<>();
            for (CartItem item : cart.getItems()) {
                OrderItemDTO itemDTO = new OrderItemDTO();
                itemDTO.setMachine(item.getCoffeeUsage().getMachine());
                itemDTO.setQuantity(item.getQuantity());
                itemDTO.setCost(item.getCoffeeUsage().getCost());
                itemDTOs.add(itemDTO);
            }
            orderDTO.setItems(itemDTOs);
            orderDTO.setTotalCost(cart.getTotalCost());

            orders.add(orderDTO);
        }

        return orders;
    }
}

