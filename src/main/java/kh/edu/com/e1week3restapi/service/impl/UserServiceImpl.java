package kh.edu.com.e1week3restapi.service.impl;

import kh.edu.com.e1week3restapi.dto.UserAddDto;
import kh.edu.com.e1week3restapi.dto.UserDto;
import kh.edu.com.e1week3restapi.model.User;
import kh.edu.com.e1week3restapi.repository.UserRepository;
import kh.edu.com.e1week3restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

// User Service Implementation
@Service // refer to business logic and transaction
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void deleteById(UUID id) {

    }


    @Override
    public UserDto getById(UUID id) {
        return userRepository.findById(id)
                .map(user -> new UserDto(user.getId(), user.getFullName()))
                .orElse(null);


    }


    @Override
    public UserDto addNew(UserAddDto userAddDto) {
        User user = new User();
        user.setId(UUID.randomUUID());

        user.setFullName(userAddDto.fullName());
        user.setUsername(userAddDto.username());
        user.setPassword(userAddDto.password());
        User savedUser = userRepository.save(user);
        return new UserDto(savedUser.getId(), savedUser.getFullName());


    }


    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserDto(user.getId(),user.getFullName()))
                .toList();


    }

}
