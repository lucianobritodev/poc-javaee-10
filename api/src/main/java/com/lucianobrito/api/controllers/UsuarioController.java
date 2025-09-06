package com.lucianobrito.api.controllers;

import com.lucianobrito.core.UsuarioService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;
import lombok.NoArgsConstructor;


@Path("/usuarios")
@NoArgsConstructor(force = true)
public class UsuarioController {

    @Inject
    private UsuarioService usuarioService;

    @GET
    @Path("/v1")
    @Produces("application/json")
    public Response getUsuario() {
        return Response.ok(usuarioService.getUsuario()).build();
    }

}
