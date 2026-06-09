package com.Samuel.spring_api.controller;

import com.Samuel.spring_api.service.UserService;
import com.Samuel.spring_api.dto.UserDTO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Validated
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public List<UserDTO> getAll(){
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public UserDTO getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @GetMapping("/search")
    public List<UserDTO> findByName(@RequestParam String name) {
        return userService.findByName(name);
    }

    @GetMapping("/age/{age}")
    public List<UserDTO> findOlderThan(@PathVariable int age) {
        return userService.findOlderThan(age);
    }

    @PostMapping
    public UserDTO create(@Valid @RequestBody UserDTO dto) {
        return userService.create(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        userService.delete(id);
    }

    //Endpoint protegido de seguridad para probar
    @GetMapping("/protected")
    public String protectedEndpoint() {
    return "You are authenticated!";
}
}