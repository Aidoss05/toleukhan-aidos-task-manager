package com.aidos.toleukhanaidostaskmanager.mapper;

import com.aidos.toleukhanaidostaskmanager.dto.ToleukhanAidosUserRequestDTO;
import com.aidos.toleukhanaidostaskmanager.dto.ToleukhanAidosUserResponseDTO;
import com.aidos.toleukhanaidostaskmanager.entity.ToleukhanAidosUser;

public class ToleukhanAidosUserMapper {

    public static ToleukhanAidosUser toEntity(ToleukhanAidosUserRequestDTO dto) {

        return ToleukhanAidosUser.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .role(dto.getRole())
                .build();
    }

    public static ToleukhanAidosUserResponseDTO toResponse(ToleukhanAidosUser user) {

        return ToleukhanAidosUserResponseDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}