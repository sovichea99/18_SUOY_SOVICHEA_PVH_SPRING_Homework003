package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Event;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.EventRequest;

import java.util.List;

public interface EventService {
    List<Event> getAllEvent(Integer page,Integer size);

    Event getEventById(Long eventId);

    Event addEvent(@Valid EventRequest request);

    Event updateEvent(Long eventId, EventRequest request);

    void deleteEvent(Long eventId);
}
