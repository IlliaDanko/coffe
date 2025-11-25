package org.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.dto.CoffeeUsageAdminDTO;
import org.dto.CoffeeUsageClientDTO;
import org.entity.CoffeeUsage;
import org.service.CoffeeUsageService;

import java.util.List;

@Path("/coffee")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CoffeeUsageResource {

    @Inject
    CoffeeUsageService service;


    //Client
    @GET
    @Path("/client")
    public List<CoffeeUsageClientDTO> getClientView() {
        return service.getAllClient();
    }

    @GET
    @Path("/admin")
    public List<CoffeeUsageAdminDTO> getAdminView() {
        return service.getAllAdmin();
    }

    @GET
    @Path("/admin/{id}")
    public CoffeeUsage getById(@PathParam("id") Long id) {
        CoffeeUsage usage = service.findById(id);
        if (usage == null) {
            throw new NotFoundException("CoffeeUsage not found");
        }
        return usage;
    }

    @POST
    @Path("/admin")
    public Response add(CoffeeUsage usage) {
        long id = service.add(usage);
        return Response.ok(id).build();
    }

    @PUT
    @Path("/admin/{id}")
    public Response update(@PathParam("id") Long id, CoffeeUsage updatedUsage) {
        boolean updated = service.update(id, updatedUsage);
        if (updated) {
            return Response.noContent().build();
        } else {
            throw new NotFoundException("CoffeeUsage not found");
        }
    }

    @DELETE
    @Path("/admin/{id}")
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = service.deleteById(id);
        if (deleted) {
            return Response.noContent().build();
        } else {
            throw new NotFoundException("CoffeeUsage not found");
        }
    }
}


