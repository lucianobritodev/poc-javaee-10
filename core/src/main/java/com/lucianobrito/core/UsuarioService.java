package com.lucianobrito.core;

import com.lucianobrito.core.dtos.UsuarioDto;
import jakarta.ejb.Local;

@Local
public interface UsuarioService {

    UsuarioDto getUsuario();

}
