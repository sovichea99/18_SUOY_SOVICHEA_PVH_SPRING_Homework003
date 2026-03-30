package org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.repository;

import org.apache.ibatis.annotations.*;
import org.example._18_SUOY_SOVICHEA_PVH_SPRING_Homework003.model.entity.Attendee;

import java.util.List;

@Mapper
public interface EventAttendeeRepository {
    @Results(id = "eventAttendeeMapper", value = {
            @Result(property = "attendeeId", column = "attendee_id"),
            @Result(property = "attendeeName", column = "attendee_name"),
            @Result(property = "email", column = "email")
    })
    @Select("""
        SELECT ea.event_id, a.attendee_id, a.attendee_name, a.email
        FROM attendees a
        INNER JOIN event_attendee ea ON a.attendee_id = ea.attendee_id
        WHERE ea.event_id = #{evenId}
    """)
    List<Attendee> getAttendeeByEventId(Long evenId);

    @ResultMap("eventAttendeeMapper")
    @Insert("""
    INSERT INTO event_attendee(event_id, attendee_id)
    VALUES(#{eventId}, #{attendeeId})
    """)
    void saveEventAttendee(Long eventId, Long attendeeId);

    @Delete("""
    DELETE FROM event_attendee WHERE event_id = #{eventId}
    """)
    void deleteAttendeeByEventId(Long eventId);
}
