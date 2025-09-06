package com.lucianobrito.core.impl;

import com.lucianobrito.core.UsuarioService;
import com.lucianobrito.core.dtos.UsuarioDto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.Assert.assertNotNull;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceImplTest {

    @InjectMocks
    private UsuarioService usuarioService;

    private AutoCloseable autoCloseable;

    @BeforeEach
    public void setUp() {
        usuarioService = new UsuarioServiceImpl();
        autoCloseable = MockitoAnnotations.openMocks(this);
    }

    @AfterEach
    public void tearDown() throws Exception {
        if (autoCloseable != null) {
            autoCloseable.close();
        }
    }

    @Test
    public void getUsuario() {

        UsuarioDto usuario = usuarioService.getUsuario();

        assertNotNull(usuario);

    }
}