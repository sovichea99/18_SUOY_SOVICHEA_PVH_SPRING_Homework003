package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Venue;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.VenueRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.response.ApiResponse;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service.VenueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/venues")
@RequiredArgsConstructor
@Validated
public class VenueController {
    private final VenueService venueService;
    @GetMapping()
    public ResponseEntity<ApiResponse<List<Venue>>>  getAllVenue(@RequestParam(defaultValue = "1") @Positive Integer page, @RequestParam(defaultValue = "10") @Positive  Integer size){
        List<Venue> venues =  venueService.getAllVenue(page, size);
        ApiResponse<List<Venue>> response = ApiResponse.<List<Venue>>builder()
                .timestamp(Instant.now())
                .message("Retrieved venues successfully")
                .status(HttpStatus.OK.name())
                .payload(venues)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{venueId}")
    public ResponseEntity<ApiResponse<Venue>>  getVenueById(@PathVariable("venueId") @Positive Long venueId){
        Venue venues =  venueService.getVenueById(venueId);
        ApiResponse<Venue> response = ApiResponse.<Venue>builder()
                .timestamp(Instant.now())
                .message("Retrieved venue with id "+ venueId +" successfully")
                .status(HttpStatus.OK.name())
                .payload(venues)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse<Venue>>  addVenue(@Valid @RequestBody VenueRequest request){
        Venue venues =  venueService.addVenue(request);
        ApiResponse<Venue> response = ApiResponse.<Venue>builder()
                .timestamp(Instant.now())
                .message("Created venue successfully")
                .status(HttpStatus.CREATED.getReasonPhrase())
                .payload(venues)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @PutMapping("/{venueId}")
    public ResponseEntity<ApiResponse<Venue>>  updateVenue(@PathVariable @Positive Long venueId,
            @RequestBody VenueRequest request){
        Venue venues =  venueService.updateVenue(venueId,request);
        ApiResponse<Venue> response = ApiResponse.<Venue>builder()
                .timestamp(Instant.now())
                .message("Updated venue with id " + venueId + " successfully")
                .status(HttpStatus.OK.name())
                .payload(venues)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{venueId}")
    public ResponseEntity<ApiResponse<Venue>>  deleteVenue(@PathVariable @Positive Long venueId){
       venueService.deleteVenue(venueId);
        ApiResponse<Venue> response = ApiResponse.<Venue>builder()
                .timestamp(Instant.now())
                .message("Deleted venue with id "+ venueId+" successfully")
                .status(HttpStatus.OK.name())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
