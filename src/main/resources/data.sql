INSERT INTO venues (venue_name, location) VALUES
  ('Olympic Stadium', 'Phnom Penh'),
  ('AEON Mall 1', 'Chamkarmon, Phnom Penh'),
  ('Royal Palace', 'Daun Penh, Phnom Penh'),
  ('Tuol Sleng Museum', 'Chamkarmon, Phnom Penh'),
  ('NagaWorld', 'Tonle Bassac, Phnom Penh');

INSERT INTO events (event_name, event_date, venue_id) VALUES
  ('Tech Conference 2026', '2026-04-10', 1),
  ('Music Festival', '2026-05-15', 2),
  ('Startup Pitch Day', '2026-06-01', 3),
  ('Art Exhibition', '2026-04-20', 4),
  ('Gaming Tournament', '2026-07-05', 5);

INSERT INTO attendees (attendee_name, email) VALUES
 ('Sokha Mean', 'sokha.mean@example.com'),
 ('Dara Chan', 'dara.chan@example.com'),
 ('Srey Pov', 'srey.pov@example.com'),
 ('Vichea Sok', 'vichea.sok@example.com'),
 ('Rithy Kim', 'rithy.kim@example.com');

INSERT INTO event_attendee (attendee_id, event_id) VALUES
(1, 1),
(2, 1),
(3, 2),
(4, 3),
(3, 4),
(1, 2),
(2, 3),
(3, 1),
(4, 4),
(1, 3);