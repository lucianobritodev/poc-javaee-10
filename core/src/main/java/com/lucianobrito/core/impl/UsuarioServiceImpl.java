package com.lucianobrito.core.impl;

import com.lucianobrito.core.UsuarioService;
import com.lucianobrito.core.dtos.UsuarioDto;
import jakarta.ejb.Stateless;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Stateless
@NoArgsConstructor(force = true)
public class UsuarioServiceImpl implements UsuarioService {

    @Override
    public UsuarioDto getUsuario() {
        log.info("getUsuario");

        UsuarioDto usuarioDto = new UsuarioDto();
        usuarioDto.setNome("Luciano");
        usuarioDto.setEmail("teste@email.com");
        usuarioDto.setTelefone("11999999999");
        return usuarioDto;
    }
}
