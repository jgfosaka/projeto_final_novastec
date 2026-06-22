package com.joao.serviceo_redes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceDTO {

    private Long id;
    private String nome;
    private String ip;
    private String tipo;
}
