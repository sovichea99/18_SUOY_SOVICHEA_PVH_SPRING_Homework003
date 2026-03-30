CREATE DATABASE event_ticket_db;

CREATE TABLE venues(
    venue_id SERIAL PRIMARY KEY ,
    venue_name VARCHAR(100),
    location VARCHAR(250)
);

ALTER TABLE venues ADD CONSTRAINT unique_venue_name UNIQUE (venue_name);

CREATE TABLE events (
    event_id SERIAL PRIMARY KEY,
    event_name VARCHAR(100),
    event_date DATE,
    venue_id INT,
    CONSTRAINT fk_venues FOREIGN KEY (venue_id) REFERENCES venues(venue_id) ON DELETE CASCADE ON UPDATE CASCADE
);
ALTER TABLE events ADD CONSTRAINT unique_event_name_date UNIQUE (event_name, event_date);
create table attendees (
    attendee_id SERIAL PRIMARY KEY,
    attendee_name VARCHAR(100),
    email VARCHAR(250)
);
create table event_attendee(
    attendee_id INT,
    event_id INT,
    PRIMARY KEY (attendee_id, event_id),
    constraint fk_attendee foreign key (attendee_id) references attendees(attendee_id) on delete cascade on update cascade,
    constraint fk_event foreign key (event_id) references events(event_id) on delete cascade on update cascade
)