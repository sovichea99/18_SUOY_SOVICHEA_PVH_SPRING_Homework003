package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Event {
    private Long eventId;
    private String eventName;
    private String eventDate;
    private Venue venue;
    private List<Attendee> attendees;
}
