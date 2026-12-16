package kh.edu.com.ecommerceapi.dto;

import java.util.UUID;

public record UserDto(
        UUID id,
        String fullName
) {
}
