package com.aidos.toleukhanaidostaskmanager.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ToleukhanAidosUserResponseDTO {

    private Long id;

    private String name;

    private String email;

    private String role;
}