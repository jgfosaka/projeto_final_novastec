package com.joao.serviceo_redes.repository;

import com.joao.serviceo_redes.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long> {
}
