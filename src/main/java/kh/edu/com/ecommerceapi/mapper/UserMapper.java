package kh.edu.com.ecommerceapi.mapper;


import kh.edu.com.ecommerceapi.model.User;
import kh.edu.com.ecommerceapi.dto.UserAddDto;
import kh.edu.com.ecommerceapi.dto.UserDto;


import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface UserMapper {
    //TOO: Implement mapping logic

    User userAddtoToUser(UserAddDto userAddDto);

    UserDto userToUserDto(User user);

}
