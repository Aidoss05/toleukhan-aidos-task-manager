package com.aidos.toleukhanaidostaskmanager.service;

import com.aidos.toleukhanaidostaskmanager.dto.ToleukhanAidosUserRequestDTO;
import com.aidos.toleukhanaidostaskmanager.dto.ToleukhanAidosUserResponseDTO;
import com.aidos.toleukhanaidostaskmanager.entity.ToleukhanAidosUser;
import com.aidos.toleukhanaidostaskmanager.mapper.ToleukhanAidosUserMapper;
import com.aidos.toleukhanaidostaskmanager.repository.ToleukhanAidosUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class ToleukhanAidosUserService {

    private final ToleukhanAidosUserRepository userRepository;

    public ToleukhanAidosUserResponseDTO createUser(ToleukhanAidosUserRequestDTO dto) {

        ToleukhanAidosUser user =
                ToleukhanAidosUserMapper.toEntity(dto);

        ToleukhanAidosUser savedUser =
                userRepository.save(user);

        return ToleukhanAidosUserMapper
                .toResponse(savedUser);
    }

    public List<ToleukhanAidosUserResponseDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(ToleukhanAidosUserMapper::toResponse)
                .toList();
    }

    public ToleukhanAidosUserResponseDTO updateUser(
            Long id,
            ToleukhanAidosUserRequestDTO dto) {

        ToleukhanAidosUser user =
                userRepository.findById(id)
                        .orElseThrow();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());

        ToleukhanAidosUser updatedUser =
                userRepository.save(user);

        return ToleukhanAidosUserMapper
                .toResponse(updatedUser);
    }

    public void deleteUser(Long id) {

        userRepository.deleteById(id);
    }

    public Page<ToleukhanAidosUserResponseDTO> searchUsers(
            String name,
            int page,
            int size,
            String sortBy) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(sortBy)
                );

        return userRepository
                .findByNameContainingIgnoreCase(name, pageable)
                .map(ToleukhanAidosUserMapper::toResponse);
    }

    @Async
    public CompletableFuture<String> sendWelcomeMessage() {

        return CompletableFuture.completedFuture(
                "Welcome message sent"
        );
    }
}