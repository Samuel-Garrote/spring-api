package com.Samuel.spring_api.service;
import com.Samuel.spring_api.dto.UserDTO;
import com.Samuel.spring_api.model.User;
import com.Samuel.spring_api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDTO> getAll() {
        return userRepository.findAll()
            .stream()
            .map(user -> new UserDTO(user.getName(), user.getAge()))
            .collect(Collectors.toList());
    }

    public UserDTO getById(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return new UserDTO(user.getName(), user.getAge());
    }

    public UserDTO create(UserDTO dto){
      User user = new User(dto.getName(), dto.getAge());
      User saved = userRepository.save(user);
      return new UserDTO(saved.getName(), saved.getAge());
    }

    public void delete(Long id){
      userRepository.deleteById(id);
    }

    //Metodos del repositorio

public List<UserDTO> findByName(String name) {
    return userRepository.findByName(name)
        .stream()
        .map(user -> new UserDTO(user.getName(), user.getAge()))
        .collect(Collectors.toList());
}

public List<UserDTO> findOlderThan(int age) {
    return userRepository.findUsersOlderThan(age)
        .stream()
        .map(user -> new UserDTO(user.getName(), user.getAge()))
        .collect(Collectors.toList());
}
}