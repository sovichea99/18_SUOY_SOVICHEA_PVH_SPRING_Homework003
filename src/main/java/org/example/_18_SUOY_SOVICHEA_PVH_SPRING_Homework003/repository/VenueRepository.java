package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository;

import org.apache.ibatis.annotations.*;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Venue;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.VenueRequest;

import java.util.List;

@Mapper
public interface VenueRepository {
    @Results(id = "venueMapper", value = {
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venueName", column = "venue_name"),
            @Result(property = "location", column = "location")
    })
    @Select("""
    SELECT * FROM venues  order by venue_id limit #{size} offset #{offset}
    """)
    List<Venue> getAllVenue(int offset, Integer size);

    @ResultMap("venueMapper")
    @Select("""
    SELECT * FROM venues where venue_id = #{venueId}
    """)
    Venue getVenueById(Long venueId);

    @ResultMap("venueMapper")
    @Select("""
    INSERT INTO venues VALUES(default, #{req.venueName}, #{req.location}) returning *
    """)
    Venue addVenue(@Param("req") VenueRequest request);

    @ResultMap("venueMapper")
    @Select("""
    UPDATE venues SET venue_name = #{req.venueName}, location = #{req.location}
    WHERE venue_id = #{venueId}
    RETURNING *
    """)
    Venue updateVenue(Long venueId, @Param("req") VenueRequest request);

    @ResultMap("venueMapper")
    @Select("""
    DELETE FROM venues WHERE venue_id = #{venueId} returning *
    """)
    Venue deleteVenue(Long venueId);

    @Select("""
    SELECT COUNT(*) > 0 FROM venues WHERE venue_name = #{name}
    """)
    boolean existsByName(@Param("name") String name);
}
