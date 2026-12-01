package kh.edu.com.e1week3restapi.dto;

public record UserAddDto(
        String username,
        String password,
        String fullName
) {
}
