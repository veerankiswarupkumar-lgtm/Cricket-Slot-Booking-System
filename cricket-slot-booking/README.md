# Cricket Slot Booking System

A Spring Boot REST API for booking cricket ground slots, secured with JWT authentication.

## Tech Stack

- **Java 17**
- **Spring Boot 3.2**
- **Spring Security + JWT**
- **Spring Data JPA**
- **MySQL**
- **Lombok**
- **Maven**

---

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8+

### Setup

1. **Clone the repository**
   ```bash
   git clone <repo-url>
   cd cricket-slot-booking
   ```

2. **Configure the database** in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/cricket_booking
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

---

## API Endpoints

### Auth
| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| POST | `/api/auth/register` | Public | Register a new user |
| POST | `/api/auth/login` | Public | Login and get JWT token |

### Users
| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| GET | `/api/users/me` | Authenticated | Get current user |
| GET | `/api/users` | Admin | Get all users |
| GET | `/api/users/{id}` | Admin | Get user by ID |
| PUT | `/api/users/{id}` | Owner | Update user |
| DELETE | `/api/users/{id}` | Admin | Delete user |

### Grounds
| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| GET | `/api/grounds/public/all` | Public | Get all grounds |
| GET | `/api/grounds/public/available` | Public | Get available grounds |
| GET | `/api/grounds/{id}` | Authenticated | Get ground by ID |
| POST | `/api/grounds` | Admin | Create ground |
| PUT | `/api/grounds/{id}` | Admin | Update ground |
| DELETE | `/api/grounds/{id}` | Admin | Delete ground |

### Slots
| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| GET | `/api/slots/ground/{groundId}` | Authenticated | Get slots by ground |
| GET | `/api/slots/ground/{groundId}/available?date=YYYY-MM-DD` | Authenticated | Get available slots |
| GET | `/api/slots/{id}` | Authenticated | Get slot by ID |
| POST | `/api/slots?groundId={id}` | Admin | Create slot |
| PUT | `/api/slots/{id}` | Admin | Update slot |
| DELETE | `/api/slots/{id}` | Admin | Delete slot |

### Bookings
| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| POST | `/api/bookings` | Authenticated | Create booking |
| GET | `/api/bookings/my` | Authenticated | Get my bookings |
| GET | `/api/bookings/{id}` | Authenticated | Get booking by ID |
| GET | `/api/bookings` | Admin | Get all bookings |
| PATCH | `/api/bookings/{id}/cancel` | Owner | Cancel booking |

---

## Authentication

Include the JWT token in the `Authorization` header:

```
Authorization: Bearer <your_token>
```

---

## Sample Request Bodies

### Register
```json
{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "password123",
  "phoneNumber": "9876543210"
}
```

### Login
```json
{
  "username": "john_doe",
  "password": "password123"
}
```

### Create Booking
```json
{
  "slotId": 1,
  "notes": "Team practice session"
}
```
