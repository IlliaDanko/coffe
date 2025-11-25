package org.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.dto.CartDTO;
import org.dto.CartItemDTO;
import org.entity.Cart;
import org.service.CartService;

@Path("/cart")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CartResource {

    @Inject
    CartService cartService;

    @POST
    public Response createCart() {
        Cart cart = cartService.createCart();
        return Response.ok(cart.getId()).build();
    }

    @GET
    @Path("/{cartId}")
    public CartDTO getCart(@PathParam("cartId") Long cartId) {
        return cartService.getCartWithTotal(cartId);
    }

    @POST
    @Path("/{cartId}/items")
    public Response addItem(@PathParam("cartId") Long cartId, CartItemDTO itemDTO) {
        try {
            cartService.addItemToCart(cartId, itemDTO.getCoffeeUsageId(), itemDTO.getQuantity());
            return Response.noContent().build();
        } catch (WebApplicationException e) {
            throw e;
        }
    }


    @PUT
    @Path("/{cartId}/items/{itemId}")
    public Response updateItemQuantity(@PathParam("cartId") Long cartId, @PathParam("itemId") Long itemId,
                                       CartItemDTO itemDTO) {
        cartService.updateItemQuantity(cartId, itemId, itemDTO.getQuantity());
        return Response.noContent().build();
    }

    @DELETE
    @Path("/{cartId}/items/{itemId}")
    public Response removeItem(@PathParam("cartId") Long cartId, @PathParam("itemId") Long itemId) {
        cartService.removeItem(cartId, itemId);
        return Response.noContent().build();
    }

    @DELETE
    @Path("/{cartId}/items")
    public Response clearCart(@PathParam("cartId") Long cartId) {
        cartService.clearCart(cartId);
        return Response.noContent().build();
    }

    @POST
    @Path("/{cartId}/checkout")
    public Response checkout(@PathParam("cartId") Long cartId) {
        cartService.checkout(cartId);
        return Response.ok("Order placed").build();
    }
}
