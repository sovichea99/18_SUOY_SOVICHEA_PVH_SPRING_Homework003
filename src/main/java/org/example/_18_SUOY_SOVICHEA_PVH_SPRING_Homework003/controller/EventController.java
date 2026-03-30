package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Event;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.EventRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.response.ApiResponse;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
@Validated
public class EventController {
    private final EventService  eventService;
    @GetMapping()
    public ResponseEntity<ApiResponse<List<Event>>>  getAllEvent(@RequestParam(defaultValue = "1") @Positive Integer page, @RequestParam(defaultValue = "10") @Positive  Integer size){
        List<Event> events =  eventService.getAllEvent(page, size);
        ApiResponse<List<Event>> response = ApiResponse.<List<Event>>builder()
                .timestamp(Instant.now())
                .message("Retrieved events successfully")
                .status(HttpStatus.OK.name())
                .payload(events)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<ApiResponse<Event>>  getEventById(@PathVariable("eventId") @Positive Long eventId){
        Event event =  eventService.getEventById(eventId);
        ApiResponse<Event> response = ApiResponse.<Event>builder()
                .timestamp(Instant.now())
                .message("Retrieved event with id "+ eventId +" successfully")
                .status(HttpStatus.OK.name())
                .payload(event)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse<Event>>  addEvent(@RequestBody @Valid  EventRequest request){
        Event event =  eventService.addEvent(request);
        ApiResponse<Event> response = ApiResponse.<Event>builder()
                .timestamp(Instant.now())
                .message("Created venue successfully")
                .status(HttpStatus.CREATED.getReasonPhrase())
                .payload(event)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @PutMapping("/{eventId}")
    public ResponseEntity<ApiResponse<Event>>  updateEvent(@PathVariable @Positive Long eventId,
                                                           @Valid @RequestBody EventRequest request){
        Event event =  eventService.updateEvent(eventId,request);
        ApiResponse<Event> response = ApiResponse.<Event>builder()
                .timestamp(Instant.now())
                .message("Updated event with id " + eventId + " successfully")
                .status(HttpStatus.OK.name())
                .payload(event)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<ApiResponse<Event>>  deleteEvent(@PathVariable @Positive Long eventId){
        eventService.deleteEvent(eventId);
        ApiResponse<Event> response = ApiResponse.<Event>builder()
                .timestamp(Instant.now())
                .message("Deleted event with id "+ eventId+" successfully")
                .status(HttpStatus.OK.name())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}

