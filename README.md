# 🏟️ Turf Booking Application

A full-stack **Turf Booking System** that allows users to browse sports turfs, book available time slots, make payments, and manage bookings. The application includes **secure authentication**, **role-based access**, and **admin management dashboard**.

---

# 📌 Features

## 👤 User Features

* User Registration & Login (JWT Authentication)
* View Available Turfs
* Search Turfs by Location/Sport
* Check Available Time Slots
* Book Turf
* Online Payment Integration (Razorpay)
* View Booking History
* Cancel Booking

## 🛠️ Admin Features

* Add / Update / Delete Turf
* Upload Turf Images
* Manage Bookings
* Manage Users
* View Dashboard Analytics
* Slot Availability Management

---

# 🏗️ Tech Stack

### Frontend

* React.js
* Tailwind CSS
* Vite
* Axios
* React Router

### Backend

* Spring Boot
* Spring Security
* JWT Authentication
* Spring Data JPA
* Hibernate

### Database

* PostgreSQL

### Payment

* Razorpay Integration

### DevOps

* Docker (Optional)
* Maven
* Git & GitHub

---

# 📂 Project Structure

```
turf-booking-app
│
├── frontend (React + Vite)
│   ├── components
│   ├── pages
│   ├── services
│   └── App.jsx
│
├── backend (Spring Boot)
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   ├── security
│   └── config
│
└── README.md
```

---

# 🔐 Authentication Flow

1. User Login/Register
2. Backend validates credentials
3. JWT Token generated
4. Token sent to frontend
5. Frontend stores token
6. Token sent in Authorization header
7. Backend validates token for secured APIs

---

# ⚙️ Installation & Setup

## 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/turf-booking-app.git
cd turf-booking-app
```

---

## 2️⃣ Backend Setup (Spring Boot)

### Configure PostgreSQL

Update `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/turf_booking
spring.datasource.username=postgres
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

jwt.secret=yourSecretKey
jwt.expiration=86400000
```

### Run Backend

```bash
cd backend
mvn spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

---

## 3️⃣ Frontend Setup (React)

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on:

```
http://localhost:5173
```

---

# 💳 Razorpay Payment Integration

1. Create Razorpay Account
2. Get Key ID & Secret
3. Add in Backend

```properties
razorpay.key=your_key
razorpay.secret=your_secret
```

---

# 📡 API Endpoints

## Auth APIs

```
POST /api/auth/register
POST /api/auth/login
```

## Turf APIs

```
GET    /api/turfs
POST   /api/turfs (Admin)
PUT    /api/turfs/{id}
DELETE /api/turfs/{id}
```

## Booking APIs

```
POST /api/bookings
GET  /api/bookings/user
GET  /api/bookings/admin
```

---

# 🔄 Booking Flow

1. User selects turf
2. Select date & time slot
3. Check availability
4. Create booking
5. Payment (Razorpay)
6. Booking confirmed
7. Save booking in database

---

# 🧠 Concurrency Handling (Double Booking Prevention)

* Database unique constraint
* Transactional service layer
* Pessimistic / Optimistic locking
* Slot availability check before booking

---

# 🐳 Docker Setup (Optional)

### Build Backend Image

```bash
docker build -t turf-backend .
```

### Run Container

```bash
docker run -p 8080:8080 turf-backend
```

---

# 🚀 Future Enhancements

* Email Notifications
* SMS Booking Alerts
* Google Maps Integration
* Turf Reviews & Ratings
* Real-time Slot Updates (WebSocket)
* Mobile App Version

---

# 👨‍💻 Author

**Aditya Kute**
Backend Java Developer
Spring Boot | React.js | PostgreSQL | JWT

---

# ⭐ Support

If you like this project, give it a ⭐ on GitHub!
