package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventRequest {
    @NotBlank(message = "Event name cannot be blank")
    private String eventName;
    @NotNull(message = "Event date cannot be null")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @FutureOrPresent(message = "Event date must be in the future")
    private LocalDate eventDate;
    @NotNull(message = "Venue ID cannot be null")
    @Min(value = 1, message = "Venue ID must be positive number")
    private Long venueId;
    private List<@Positive(message = "Attendee ID must be positive number") Long> attendeeIds;
}
