package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service;

import jakarta.validation.Valid;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Venue;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.VenueRequest;

import java.util.List;

public interface VenueService {
    List<Venue> getAllVenue(Integer page, Integer size);

    Venue getVenueById(Long venueId);

    Venue addVenue(@Valid VenueRequest request);

    Venue updateVenue(Long venueId, VenueRequest request);

    void deleteVenue(Long venueId);
}
