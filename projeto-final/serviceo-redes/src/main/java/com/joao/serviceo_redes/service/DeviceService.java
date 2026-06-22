package com.joao.serviceo_redes.service;

import com.joao.serviceo_redes.dto.DeviceDTO;
import com.joao.serviceo_redes.model.Device;
import com.joao.serviceo_redes.repository.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeviceService {

    private final DeviceRepository repository;

    public DeviceService(DeviceRepository repository) {
        this.repository = repository;
    }

    public List<DeviceDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public DeviceDTO buscarPorId(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    public DeviceDTO adicionar(DeviceDTO dto) {
        Device device = toEntity(dto);
        device.setId(null);
        Device salvo = repository.save(device);
        return toDTO(salvo);
    }

    public DeviceDTO atualizar(Long id, DeviceDTO novo) {
        if (!repository.existsById(id)) {
            return null;
        }
        Device device = toEntity(novo);
        device.setId(id);
        Device atualizado = repository.save(device);
        return toDTO(atualizado);
    }

    public boolean remover(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    private DeviceDTO toDTO(Device device) {
        return new DeviceDTO(device.getId(), device.getNome(), device.getIp(), device.getTipo());
    }

    private Device toEntity(DeviceDTO dto) {
        return new Device(dto.getId(), dto.getNome(), dto.getIp(), dto.getTipo());
    }
}
