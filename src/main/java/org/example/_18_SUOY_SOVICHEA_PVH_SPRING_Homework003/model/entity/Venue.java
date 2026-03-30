package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Venue {
    private Long venueId;
    private String venueName;
    private String location;
}
