package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service.Impl;

import lombok.RequiredArgsConstructor;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.exception.ConflictException;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.exception.NotFoundException;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Venue;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.VenueRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository.VenueRepository;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.service.VenueService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
@Service
@Validated
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {
    private final VenueRepository venueRepository;

    @Override
    public List<Venue> getAllVenue(Integer page, Integer size) {
        int offset = (page - 1) * size;
        return venueRepository.getAllVenue(offset, size);
    }

    @Override
    public Venue getVenueById(Long venueId) {
        Venue venue = venueRepository.getVenueById(venueId);
        if (venue == null) {
            throw new NotFoundException("Venue with id " + venueId + " not found");
        }
        return venue;
    }

    @Override
    public Venue addVenue(VenueRequest request) {
        boolean exists = venueRepository.existsByName(request.getVenueName());
        if (exists) {
            throw new ConflictException("Venue name already exists");
        }
        return venueRepository.addVenue(request);
    }

    @Override
    public Venue updateVenue(Long venueId, VenueRequest request) {
        Venue updateVenue = venueRepository.updateVenue(venueId, request);
        if (updateVenue == null){
            throw  new NotFoundException("Venue with id " + venueId + " not found");
        }
        return updateVenue;
    }

    @Override
    public void deleteVenue(Long venueId) {
        Venue deleteVenue = venueRepository.deleteVenue(venueId);
        if (deleteVenue == null){
            throw  new NotFoundException("Venue with id " + venueId + " not found");
        }
    }
}
