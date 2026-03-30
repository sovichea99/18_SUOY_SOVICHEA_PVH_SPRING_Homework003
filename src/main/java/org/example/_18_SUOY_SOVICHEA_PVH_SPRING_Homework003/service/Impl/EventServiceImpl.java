package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service.Impl;

import lombok.RequiredArgsConstructor;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.exception.ConflictException;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.exception.NotFoundException;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Attendee;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Event;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Venue;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.EventRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository.AttendeeRepository;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository.EventAttendeeRepository;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository.EventRepository;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository.VenueRepository;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service.EventService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    private final EventAttendeeRepository eventAttendeeRepository;
    private final AttendeeRepository attendeeRepository;
    private final VenueRepository venueRepository;

    @Override
    public List<Event> getAllEvent(Integer page,Integer size) {
        int offset = (page - 1 ) * size;
        return eventRepository.getAllEvent(offset, size);
    }

    @Override
    public Event getEventById(Long eventId) {
        Event event = eventRepository.getEventById(eventId);
        if(event==null){
            throw new NotFoundException("Event with ID "+eventId+" not found");
        }
        return event;
    }

    @Override
    public Event addEvent(EventRequest request) {
        if(eventRepository.existsByNameAndDate(request.getEventName(), request.getEventDate())){
            throw  new ConflictException("Event name already exists on this date");
        }
        Event event = eventRepository.addEvent(request);
        if(request.getAttendeeIds() != null){
            for(Long attendeeId : request.getAttendeeIds()){
                Attendee attendee = attendeeRepository.getAttendeeById(attendeeId);
                if(attendee==null){
                    throw new NotFoundException("Attendee with ID " + attendeeId + " not found");
                }
                eventAttendeeRepository.saveEventAttendee(event.getEventId(), attendeeId);
            }
        }
        return eventRepository.getEventById(event.getEventId());
    }

    @Override
    public Event updateEvent(Long eventId, EventRequest request) {
        Event event = eventRepository.getEventById(eventId);
        if(event == null){
            throw new NotFoundException("Event with ID " + eventId + " not found");
        }
        if(eventRepository.existsByNameAndDate(request.getEventName(), request.getEventDate())){
            throw new ConflictException("Event name already exists on this date");
        }
        Venue venue = venueRepository.getVenueById(request.getVenueId());
        if(venue == null){
            throw new NotFoundException("Venue with ID " + request.getVenueId() + " not found");
        }
        if(request.getAttendeeIds() != null){
            for(long attendeeId : request.getAttendeeIds()){
                Attendee attendee = attendeeRepository.getAttendeeById(attendeeId);
                if(attendee == null){
                    throw new NotFoundException("Attendee with ID " + attendeeId + " not found");
                }
            }
        }
        eventRepository.updateEvent(eventId, request);
        eventAttendeeRepository.deleteAttendeeByEventId(eventId);

        if(request.getAttendeeIds() != null){
            for(long attendeeId : request.getAttendeeIds()){
                eventAttendeeRepository.saveEventAttendee(eventId, attendeeId);
            }
        }
        return eventRepository.getEventById(eventId);
    }

    @Override
    public void deleteEvent(Long eventId) {
        Event event = eventRepository.getEventById(eventId);
        if(event == null){
            throw new NotFoundException("Event with ID "+eventId+" not found");
        }
        eventRepository.deleteEvent(eventId);
    }
}
