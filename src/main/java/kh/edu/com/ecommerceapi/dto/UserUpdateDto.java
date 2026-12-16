package kh.edu.com.ecommerceapi.dto;

import java.util.UUID;

public record UserUpdateDto(
        String fullName,
        UUID id
) {
}
