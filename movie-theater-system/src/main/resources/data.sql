INSERT INTO movie (movie_name, genre, language, release_year, duration, rating, poster_url) VALUES
('Galactic Heroes', 'Action', 'English', 2024, 132, 8.9, 'https://images.pexels.com/photos/16343693/pexels-photo-16343693.jpeg'),
('Memory Lane', 'Romance', 'English', 2023, 118, 7.9, 'https://images.pexels.com/photos/13366126/pexels-photo-13366126.jpeg'),
('Skyline Showdown', 'Thriller', 'English', 2022, 127, 8.2, 'https://images.pexels.com/photos/11418537/pexels-photo-11418537.jpeg'),
('Neon Nights', 'Sci-Fi', 'English', 2024, 145, 9.1, 'https://images.pexels.com/photos/11331683/pexels-photo-11331683.jpeg'),
('Dream Chasers', 'Drama', 'Hindi', 2023, 125, 8.0, 'https://images.pexels.com/photos/13454552/pexels-photo-13454552.jpeg'),
('Hidden Truth', 'Mystery', 'English', 2022, 133, 7.8, 'https://images.pexels.com/photos/11105619/pexels-photo-11105619.jpeg'),
('Forest Adventure', 'Family', 'English', 2021, 110, 8.5, 'https://images.pexels.com/photos/7685158/pexels-photo-7685158.jpeg'),
('Urban Beats', 'Music', 'Hindi', 2023, 121, 8.4, 'https://images.pexels.com/photos/14680627/pexels-photo-14680627.jpeg'),
('Retro Rush', 'Comedy', 'English', 2022, 114, 7.5, 'https://images.pexels.com/photos/1239291/pexels-photo-1239291.jpeg'),
('Golden Legacy', 'Historical', 'English', 2020, 150, 9.0, 'https://images.pexels.com/photos/1544340/pexels-photo-1544340.jpeg');

INSERT INTO theatre (theatre_name, address, city, capacity) VALUES
('CineTown Theatre', '123 Galaxy Avenue', 'Mumbai', 320),
('Starplex Cinema', '45 Central Street', 'Pune', 240),
('City Lights Theatre', '88 Park Road', 'Mumbai', 420),
('Royal Screens', '10 Colonial Boulevard', 'Delhi', 380),
('Silver Frame', '77 Sunset Drive', 'Bangalore', 230),
('Avalon Cinemas', '9 Maple Avenue', 'Chennai', 310),
('Crown Plaza', '14 Riverside Street', 'Mumbai', 450),
('Infinity Theatre', '28 Ocean Road', 'Pune', 260),
('Metro Movie Hall', '80 City Center', 'Hyderabad', 290),
('Grand Gala', '62 Kingsway', 'Delhi', 360);

INSERT INTO show_table (show_time, show_date, ticket_price, movie_id, theatre_id) VALUES
('18:30:00', '2024-05-20', 280.0, 1, 1),
('21:00:00', '2024-05-20', 300.0, 2, 2),
('15:45:00', '2024-05-21', 260.0, 3, 3),
('20:00:00', '2024-05-22', 320.0, 4, 4),
('17:15:00', '2024-05-22', 250.0, 5, 5),
('19:30:00', '2024-05-23', 290.0, 6, 6),
('16:00:00', '2024-05-23', 240.0, 7, 7),
('21:30:00', '2024-05-24', 275.0, 8, 8),
('18:45:00', '2024-05-24', 305.0, 9, 9),
('20:15:00', '2024-05-25', 330.0, 10, 10);
