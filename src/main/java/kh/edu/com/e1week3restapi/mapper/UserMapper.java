package kh.edu.com.e1week3restapi.mapper;


import kh.edu.com.e1week3restapi.model.User;
import kh.edu.com.e1week3restapi.dto.UserAddDto;
import kh.edu.com.e1week3restapi.dto.UserDto;


import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface UserMapper {
    //TOO: Implement mapping logic

    User userAddtoToUser(UserAddDto userAddDto);

    UserDto userToUserDto(User user);

}
