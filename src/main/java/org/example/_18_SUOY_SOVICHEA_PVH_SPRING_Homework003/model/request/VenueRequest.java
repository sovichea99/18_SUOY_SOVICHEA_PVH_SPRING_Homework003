package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VenueRequest {
    @NotBlank(message = "Venue name cannot be blank")
    @Schema(defaultValue = "KSHRD")
    private String venueName;
    @NotBlank(message = "location cannot be blank")
    @Schema(defaultValue = "Boeng Kok II")
    private String location;
}
