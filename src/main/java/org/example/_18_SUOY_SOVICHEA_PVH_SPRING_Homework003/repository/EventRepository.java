package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository;

import org.apache.ibatis.annotations.*;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Event;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.EventRequest;

import java.util.List;

@Mapper
public interface EventRepository {
    @Results(id = "eventMapper", value = {
            @Result(property = "eventId", column = "event_id"),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venue", column = "venue_id",
                    one = @One(select = "org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository.VenueRepository.getVenueById")),
            @Result(property = "attendees", column = "event_id",
            many = @Many(select = "org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository.EventAttendeeRepository.getAttendeeByEventId"))
    })
    @Select("""
    SELECT * FROM events order by event_id  limit #{size} offset #{offset}
    """)
    List<Event> getAllEvent(int offset, Integer size);

    @ResultMap("eventMapper")
    @Select("""
    SELECT * FROM events where event_id = #{eventId}
    """)
    Event getEventById(Long eventId);

    @ResultMap("eventMapper")
    @Select("""
    INSERT INTO events VALUES(default, #{req.eventName}, #{req.eventDate}, #{req.venueId}) returning *
    """)
    Event addEvent(@Param("req") EventRequest request);

    @ResultMap("eventMapper")
    @Select("""
    UPDATE events SET event_name = #{req.eventName}, event_date = #{req.eventDate}, venue_id = #{req.venueId}
    WHERE event_id = #{eventId}
    RETURNING *
    """)
    void updateEvent(Long eventId, @Param("req") EventRequest request);

    @ResultMap("eventMapper")
    @Select("""
    DELETE FROM events WHERE event_id = #{eventId} returning *
    """)
    void deleteEvent(Long eventId);

    @Select("""
    SELECT EXISTS(SELECT 1 FROM events WHERE event_name = #{eventName} AND event_date = #{eventDate})
    """)
    boolean existsByNameAndDate(String eventName,java.time.LocalDate eventDate);
}
