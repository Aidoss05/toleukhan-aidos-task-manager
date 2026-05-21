package com.aidos.toleukhanaidostaskmanager.controller;

import com.aidos.toleukhanaidostaskmanager.dto.ToleukhanAidosUserRequestDTO;
import com.aidos.toleukhanaidostaskmanager.dto.ToleukhanAidosUserResponseDTO;
import com.aidos.toleukhanaidostaskmanager.service.ToleukhanAidosUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class ToleukhanAidosUserController {

    private final ToleukhanAidosUserService userService;

    @PostMapping
    public ToleukhanAidosUserResponseDTO createUser(
            @Valid @RequestBody ToleukhanAidosUserRequestDTO dto) {

        return userService.createUser(dto);
    }

    @GetMapping
    public List<ToleukhanAidosUserResponseDTO> getAllUsers() {

        return userService.getAllUsers();
    }

    @PutMapping("/{id}")
    public ToleukhanAidosUserResponseDTO updateUser(
            @PathVariable Long id,
            @RequestBody ToleukhanAidosUserRequestDTO dto) {

        return userService.updateUser(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return "User deleted successfully";
    }

    @GetMapping("/search")
    public Page<ToleukhanAidosUserResponseDTO> searchUsers(

            @RequestParam String name,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(defaultValue = "name")
            String sortBy
    ) {

        return userService.searchUsers(
                name,
                page,
                size,
                sortBy
        );
    }

    @PostMapping("/upload")
    public String uploadFile(
            @RequestParam MultipartFile file) {

        return file.getOriginalFilename();
    }
}