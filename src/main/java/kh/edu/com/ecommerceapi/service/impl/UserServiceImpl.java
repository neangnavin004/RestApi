
package kh.edu.com.ecommerceapi.service.impl;


import kh.edu.com.ecommerceapi.dto.UserAddDto;
import kh.edu.com.ecommerceapi.dto.UserDto;
import kh.edu.com.ecommerceapi.dto.UserUpdateDto;
import kh.edu.com.ecommerceapi.mapper.UserMapper;
import kh.edu.com.ecommerceapi.model.User;
import kh.edu.com.ecommerceapi.repository.UserRepository;
import kh.edu.com.ecommerceapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

<<<<<<< HEAD:src/main/java/kh/edu/com/ecommerceapi/service/impl/UserServiceImpl.java
=======

>>>>>>> origin/main:src/main/java/kh/edu/com/e1week3restapi/service/impl/UserServiceImpl.java
// User Service Implementation
@Service // refer to business logic and transaction
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDto updateById(UUID id, UserUpdateDto userUpdateDto){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User Not Found"
                ));
        user.setFullName(userUpdateDto.fullName());
        userRepository.save(user);

        return userMapper.userToUserDto(user);

    }

    @Override
    public void deleteById(UUID id) {
        //Validate user ID


        if (!userRepository.existsById(id)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User has not found"
            );
        }
        userRepository.deleteById(id);
    }

    @Override
    public UserDto addNew(UserAddDto userAddDto) {
        if (userRepository.existsByUsername(userAddDto.username())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exitsts"
            );
        }

        User user = userMapper.userAddtoToUser(userAddDto);
        user.setId(UUID.randomUUID());
        User savedUser = userRepository.save(user);
        return new UserDto(savedUser.getId(), savedUser.getFullName());
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::userToUserDto)
                .toList();
    }
    @Override
    public UserDto getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::userToUserDto)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User has not found"
                ));
    }

}

