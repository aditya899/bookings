# Bookings Application

A Spring Boot application for managing movie bookings, theatres, shows, and seat reservations.

## Features

- Manage movies, theatres, shows, and seat allocations
- Book and cancel tickets (single and bulk)
- Allocate seats to shows
- Query shows by movie, city, and date
- RESTful API design

## Project Structure

```
src/
  main/
    java/
      com/
        xyz/
          bookings/
            BookingsApplication.java
            config/
            controller/
            dto/
            entity/
            exception/
            repository/
            service/
            strategy/
    resources/
      application.properties
      application.yml
      db/
        migration/
  test/
    java/
      com/
        xyz/
          bookings/
            BookingsApplicationTests.java
```

## Main Entities

- **Movie**: title, language, genre, duration
- **Theatre**: name, city, address, total screens
- **Show**: movie, theatre, date, time, status
- **Seat**: show, seat number, type, status, price
- **Booking**: user, show, seats, amounts, status

## API Endpoints

### Movies (to be implemented)
- `POST   /api/v1/movies`         - Add a new movie
- `GET    /api/v1/movies`         - List all movies (filter by genre/language)
- `GET    /api/v1/movies/{id}`    - Get movie details
- `PUT    /api/v1/movies/{id}`    - Update a movie
- `DELETE /api/v1/movies/{id}`    - Delete a movie

### Theatres
- `POST   /api/v1/theatres`       - Add a new theatre (to be implemented)
- `GET    /api/v1/theatres`       - List all theatres (filter by city) (to be implemented)
- `GET    /api/v1/theatres/{id}`  - Get theatre details (to be implemented)
- `PUT    /api/v1/theatres/{id}`  - Update a theatre (to be implemented)
- `DELETE /api/v1/theatres/{id}`  - Delete a theatre (to be implemented)
- `GET    /api/v1/theatres/shows` - Get theatres running a movie by city and date

### Shows
- `POST   /api/v1/shows`          - Create a show
- `PUT    /api/v1/shows/{showId}` - Update a show
- `DELETE /api/v1/shows/{showId}` - Delete a show
- `POST   /api/v1/shows/{showId}/seats` - Allocate seats to a show
- `GET    /api/v1/shows`          - List all shows (to be implemented)
- `GET    /api/v1/shows/{id}`     - Get show details (to be implemented)

### Bookings
- `POST   /api/v1/bookings`       - Book tickets
- `POST   /api/v1/bookings/bulk`  - Bulk book tickets
- `DELETE /api/v1/bookings/{bookingId}` - Cancel a booking
- `DELETE /api/v1/bookings/bulk`  - Bulk cancel bookings
- `GET    /api/v1/bookings`       - List all bookings (to be implemented)
- `GET    /api/v1/bookings/{id}`  - Get booking details (to be implemented)

### Seats (to be implemented)
- `GET    /api/v1/shows/{showId}/seats` - List all seats for a show
- `GET    /api/v1/seats/{id}`           - Get seat details

## Getting Started

1. **Clone the repository**
2. **Configure the database** in `src/main/resources/application.properties`
3. **Run database migrations** (Flyway scripts in `src/main/resources/db/migration`)
4. **Build and run the application**
   ```sh
   ./mvnw spring-boot:run
   ```
5. **Access the API** at `http://localhost:8080/api/v1/`

## Testing

Run all tests with:
```sh
./mvnw test
```

## Notes

- Some CRUD endpoints (especially for Movie, Theatre, Seat) may need to be implemented.
- DTOs are used for request/response payloads.
- Optimistic locking is used for seat booking to prevent double-booking.

---

**Generated on: March 24, 2026**
