package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository;

import org.apache.ibatis.annotations.*;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Attendee;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Venue;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.AttendeeRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.UpdateAttendeeRequest;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.request.VenueRequest;

import java.util.List;

@Mapper
public interface AttendeeRepository {
    @Results(id = "attendeeMapper", value = {
            @Result(property = "attendeeId", column = "attendee_id"),
            @Result(property = "attendeeName", column = "attendee_name"),
            @Result(property = "email", column = "email")
    })
    @Select("""
    select * from attendees order by attendee_id limit #{size} offset #{offset}
    """)
    List<Attendee> getAllAttendee(int offset, Integer size);

    @ResultMap("attendeeMapper")
    @Select("""
    SELECT * FROM attendees where attendee_id = #{attendeeId}
    """)
    Attendee getAttendeeById(Long attendee);

    @ResultMap("attendeeMapper")
    @Select("""
    INSERT INTO attendees VALUES(default, #{req.attendeeName}, #{req.email}) returning *
    """)
    Attendee addAttendee(@Param("req") AttendeeRequest request);

    @ResultMap("attendeeMapper")
    @Select("""
    UPDATE attendees SET attendee_name = #{req.attendeeName}
    WHERE attendee_id = #{attendeeId}
    RETURNING *
    """)
    Attendee updateAttendee(Long attendeeId,@Param("req") UpdateAttendeeRequest request);
    @ResultMap("attendeeMapper")
    @Select("""
    DELETE FROM attendees WHERE attendee_id = #{attendeeId} returning *
    """)
    Attendee deleteAttendee(Long attendeeId);

    @Select("""
    SELECT COUNT(*) > 0 FROM attendees WHERE email= #{email}
    """)
    boolean existsByEmail(@Param("email") String email);

    @Select("""
    SELECT COUNT(*) > 0 FROM attendees WHERE attendee_name = #{attendeeName}
    """)
    boolean existsByName(@Param("attendeeName") String attendeeName);
}
