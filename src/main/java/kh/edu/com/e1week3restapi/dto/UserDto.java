package kh.edu.com.e1week3restapi.dto;

import java.util.UUID;

public record UserDto(
        UUID id,
        String fullName
) {
}
