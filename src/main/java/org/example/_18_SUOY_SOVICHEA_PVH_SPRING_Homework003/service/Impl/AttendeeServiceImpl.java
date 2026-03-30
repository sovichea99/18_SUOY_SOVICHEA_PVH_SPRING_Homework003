package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service.Impl;

import lombok.RequiredArgsConstructor;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.exception.ConflictException;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.exception.NotFoundException;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Attendee;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.AttendeeRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.UpdateAttendeeRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository.AttendeeRepository;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service.AttendeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {
    private final AttendeeRepository attendeeRepository;
    @Override
    public List<Attendee> getAllAttendees(Integer page, Integer size) {
        int offset = (page - 1) * size;
        return attendeeRepository.getAllAttendee(offset, size);
    }

    @Override
    public Attendee getAttendeeById(Long attendeeId) {
        Attendee attendee = attendeeRepository.getAttendeeById(attendeeId);
        if(attendee == null){
            throw new NotFoundException("Attendee with id "+attendeeId+" not found");
        }
        return attendee;
    }

    @Override
    public Attendee addAttendee(AttendeeRequest request) {
        if (attendeeRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email already exists");
        }
        if (attendeeRepository.existsByName(request.getAttendeeName())) {
            throw new ConflictException("Attendee Name already exists");
        }
        return attendeeRepository.addAttendee(request);
    }

    @Override
    public Attendee updateAttendee(Long attendeeId, UpdateAttendeeRequest request) {
        Attendee updateAttendee = attendeeRepository.updateAttendee(attendeeId, request);
        if(updateAttendee == null){
            throw new NotFoundException("Attendee with id "+attendeeId+" not found");
        }
        return updateAttendee;
    }

    @Override
    public void deleteAttendee(Long attendeeId) {
        Attendee deleteAttendee = attendeeRepository.deleteAttendee(attendeeId);
        if(deleteAttendee==null){
            throw new NotFoundException("Attendee with id "+attendeeId+" not found");
        }
    }
}
