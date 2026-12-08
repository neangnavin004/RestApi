package kh.edu.com.e1week3restapi.Controller;


import kh.edu.com.e1week3restapi.dto.UserAddDto;
import kh.edu.com.e1week3restapi.dto.UserDto;
import kh.edu.com.e1week3restapi.dto.UserUpdateDto;
import kh.edu.com.e1week3restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PutMapping("/{id}")
    public UserDto updateById(@PathVariable UUID id,
                              @RequestBody UserUpdateDto userUpdateDto) {
        return null;
        //return userService.updateById(id, userUpdateDto);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteByID(@PathVariable UUID id){
        userService.deleteById(id);

    }

    @GetMapping("/{id}")
    public UserDto getById(@PathVariable UUID id){
        return userService.getById(id);

    }

    // add a new user to data
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserDto addnew(@RequestBody UserAddDto userAddDto) {
        return userService.addNew(userAddDto);

    }


    @GetMapping
    public List<UserDto> getAll(
            @RequestParam(required = false, defaultValue = "") String keyword
    ) {
        return userService.getAll();

    }
}
