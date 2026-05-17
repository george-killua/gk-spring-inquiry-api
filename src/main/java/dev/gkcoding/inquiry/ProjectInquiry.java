package dev.gkcoding.inquiry;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProjectInquiry(
    @NotBlank @Size(max = 80) String name,
    @NotBlank @Email @Size(max = 120) String email,
    @Size(max = 40) String phone,
    @NotBlank @Size(max = 80) String service,
    @NotBlank @Size(max = 2000) String message
) {}
