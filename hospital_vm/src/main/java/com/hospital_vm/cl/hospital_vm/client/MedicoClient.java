package com.hospital_vm.cl.hospital_vm.client;

import com.hospital_vm.cl.hospital_vm.dto.MedicoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "medicos", url = "http://localhost:8081/api/v1/medicos")
public interface MedicoClient {
    @GetMapping("{id}")
    MedicoDTO getById(@PathVariable("id") Integer id);
}