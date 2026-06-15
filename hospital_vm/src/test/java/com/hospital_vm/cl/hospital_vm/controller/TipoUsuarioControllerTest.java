package com.hospital_vm.cl.hospital_vm.controller;

import com.hospital_vm.cl.hospital_vm.model.TipoUsuario;
import com.hospital_vm.cl.hospital_vm.service.TipoUsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TipoUsuarioController.class)
public class TipoUsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TipoUsuarioService tipoUsuarioService;

    @Test
    void listar_DeberiaRetornarListaCuandoHayTipos() throws Exception {
        TipoUsuario t1 = new TipoUsuario(); t1.setId(1); t1.setNombre("Fonasa");
        TipoUsuario t2 = new TipoUsuario(); t2.setId(2); t2.setNombre("Isapre");

        when(tipoUsuarioService.findAll()).thenReturn(Arrays.asList(t1, t2));

        mockMvc.perform(get("/api/v1/tipos-usuario").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }

    @Test
    void listar_DeberiaRetornarNoContentCuandoNoHayTipos() throws Exception {
        when(tipoUsuarioService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/tipos-usuario").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }
}
