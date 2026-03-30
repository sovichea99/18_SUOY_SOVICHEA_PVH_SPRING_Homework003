package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendeeRequest {
    @Schema(example = "Sokha Mean")
    @NotBlank(message = "Attendee name cannot be blank")
    @Pattern( regexp = "^[a-zA-Z ]+$", message = "Attendee name must contain only letters and spaces")
    @Size(min = 1, max = 50, message = "Attendee name must be between 1 and 50 characters")
    private String attendeeName;
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email must be a valid format (e.g., abc@gmail.com)")
    @Schema(example = "abc@gmail.com")
    private String email;
}
