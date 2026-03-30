package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Attendee;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.AttendeeRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.UpdateAttendeeRequest;

import java.util.List;

public interface AttendeeService {
    List<Attendee> getAllAttendees(@Positive Integer page, @Positive Integer size);

    Attendee getAttendeeById(@Positive Long attendeeId);

    Attendee addAttendee(@Valid AttendeeRequest request);

    Attendee updateAttendee(@Positive Long attendeeId, UpdateAttendeeRequest request);

    void deleteAttendee(@Positive Long attendeeId);
}
