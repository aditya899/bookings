CREATE TABLE theatres (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(255) NOT NULL,
                          city VARCHAR(100) NOT NULL,
                          address VARCHAR(500),
                          total_screens INT
);

CREATE TABLE movies (
                        id BIGSERIAL PRIMARY KEY,
                        title VARCHAR(255),
                        language VARCHAR(50),
                        genre VARCHAR(100),
                        duration_minutes INT
);

CREATE TABLE shows (
                       id BIGSERIAL PRIMARY KEY,
                       movie_id BIGINT REFERENCES movies(id),
                       theatre_id BIGINT REFERENCES theatres(id),
                       show_date DATE NOT NULL,
                       show_time TIME NOT NULL,
                       status VARCHAR(20) DEFAULT 'ACTIVE'
);

CREATE TABLE seats (
                       id BIGSERIAL PRIMARY KEY,
                       show_id BIGINT REFERENCES shows(id),
                       seat_number VARCHAR(10),
                       type VARCHAR(20),
                       status VARCHAR(20) DEFAULT 'AVAILABLE',
                       price DOUBLE PRECISION,
                       version BIGINT DEFAULT 0
);

CREATE TABLE bookings (
                          id BIGSERIAL PRIMARY KEY,
                          user_id BIGINT NOT NULL,
                          show_id BIGINT REFERENCES shows(id),
                          total_amount DOUBLE PRECISION,
                          discount_amount DOUBLE PRECISION,
                          final_amount DOUBLE PRECISION,
                          status VARCHAR(20),
                          booked_at TIMESTAMP
);

CREATE TABLE booking_seats (
                               booking_id BIGINT REFERENCES bookings(id),
                               seat_id BIGINT
);
