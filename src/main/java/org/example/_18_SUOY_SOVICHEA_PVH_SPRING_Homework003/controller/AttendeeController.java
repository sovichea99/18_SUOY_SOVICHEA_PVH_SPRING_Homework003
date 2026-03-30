package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Attendee;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Venue;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.AttendeeRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.UpdateAttendeeRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.VenueRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.response.ApiResponse;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service.AttendeeService;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service.VenueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendees")
@RequiredArgsConstructor
@Validated
public class AttendeeController {
    private final AttendeeService attendeeService;
    @GetMapping()
    public ResponseEntity<ApiResponse<List<Attendee>>> getAllAttendees(@RequestParam(defaultValue = "1") @Positive Integer page, @RequestParam(defaultValue = "10") @Positive  Integer size){
        List<Attendee> attendees =  attendeeService.getAllAttendees(page, size);
        ApiResponse<List<Attendee>> response = ApiResponse.<List<Attendee>>builder()
                .timestamp(Instant.now())
                .message("Retrieved attendees successfully")
                .status(HttpStatus.OK.name())
                .payload(attendees)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>>  getAttendeeById(@PathVariable("attendeeId") @Positive Long attendeeId){
        Attendee attendee =  attendeeService.getAttendeeById(attendeeId);
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder()
                .timestamp(Instant.now())
                .message("Retrieved attendee with id "+ attendeeId +" successfully")
                .status(HttpStatus.OK.name())
                .payload(attendee)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse<Attendee>>  addAttendee(@Valid @RequestBody AttendeeRequest request){
        Attendee attendee = attendeeService.addAttendee(request);
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder()
                .timestamp(Instant.now())
                .message("Created attendee successfully")
                .status(HttpStatus.CREATED.getReasonPhrase())
                .payload(attendee)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @PutMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>>  updateAttendee(@PathVariable @Positive Long attendeeId,
                                                           @RequestBody UpdateAttendeeRequest request){
        Attendee attendee =  attendeeService.updateAttendee(attendeeId,request);
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder()
                .timestamp(Instant.now())
                .message("Updated attendee with id " + attendeeId + " successfully")
                .status(HttpStatus.OK.name())
                .payload(attendee)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>>  deleteAttendee(@PathVariable @Positive Long attendeeId){
        attendeeService.deleteAttendee(attendeeId);
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder()
                .timestamp(Instant.now())
                .message("Deleted attendee with id "+ attendeeId +" successfully")
                .status(HttpStatus.OK.name())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}

