package com.joao.serviceo_redes.controller;

import com.joao.serviceo_redes.dto.DeviceDTO;
import com.joao.serviceo_redes.service.DeviceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/devices")
public class DeviceController {

    private final DeviceService service;

    public DeviceController(DeviceService service) {
        this.service = service;
    }

    @GetMapping
    public List<DeviceDTO> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public DeviceDTO buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public DeviceDTO adicionar(@RequestBody DeviceDTO device) {
        return service.adicionar(device);
    }

    @PutMapping("/{id}")
    public DeviceDTO atualizar(@PathVariable Long id,
                               @RequestBody DeviceDTO device) {
        return service.atualizar(id, device);
    }

    @DeleteMapping("/{id}")
    public boolean remover(@PathVariable Long id) {
        return service.remover(id);
    }

}