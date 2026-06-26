# Printopia API

Printopia is a premium e-commerce platform designed for selling African-themed art and custom cultural pieces. This repository houses the backend RESTful API built with **Spring Boot 3** and **Java 17**.

## 🚀 Features

- **Robust Authentication:** Secure JWT-based authentication and role-based access control (USER, ADMIN).
- **Product Management:** Complete CRUD functionality for art pieces with pagination support.
- **Custom Art Commissions:** Dedicated workflow for customers to submit and track custom art commission requests.
- **Dynamic Image Optimization:** Integrated with Cloudinary to seamlessly store, optimize, and serve images in modern formats (WebP/AVIF).
- **Dual Payment Integration:** 
  - **Stripe:** Global credit card payment intent generation and webhook handling.
  - **Mpesa (Safaricom):** Mobile money integration via Daraja API (STK Push/Mpesa Express).
- **Thoroughly Tested:** Extensive service layer test coverage using JUnit 5 and Mockito.
- **API Documentation:** Interactive OpenAPI (Swagger) documentation generated automatically.

## 🛠 Tech Stack

- **Framework:** Spring Boot 3.2 (Java 17)
- **Database:** PostgreSQL & Spring Data JPA / Hibernate
- **Security:** Spring Security & JWT (JSON Web Tokens)
- **Integrations:** Stripe SDK, Cloudinary SDK, Safaricom Daraja API
- **Testing:** JUnit 5, Mockito
- **Build Tool:** Maven

## ⚙️ Prerequisites

To run this project locally, ensure you have the following installed:
- [Java Development Kit (JDK) 17](https://adoptium.net/)
- [Apache Maven](https://maven.apache.org/)
- [PostgreSQL](https://www.postgresql.org/) (Version 13+)

## 🔐 Environment Variables

The application expects several environment variables for external services and database connectivity. Create a local `.env` file or export these in your terminal before starting the application:

```env
# Database Configuration
DB_URL=jdbc:postgresql://localhost:5432/printopia
DB_USERNAME=your_db_user
DB_PASSWORD=your_db_password

# JWT Security
JWT_SECRET=your_super_secret_jwt_key_that_is_long_enough

# Cloudinary
CLOUDINARY_URL=cloudinary://API_KEY:API_SECRET@CLOUD_NAME

# Stripe
STRIPE_SECRET_KEY=sk_test_...
STRIPE_WEBHOOK_SECRET=whsec_...

# Mpesa (Daraja API)
MPESA_CONSUMER_KEY=your_consumer_key
MPESA_CONSUMER_SECRET=your_consumer_secret
MPESA_PASSKEY=your_passkey
MPESA_SHORTCODE=174379
MPESA_BASE_URL=https://sandbox.safaricom.co.ke
```

## 🚀 Getting Started

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Not-A-Phony/Printopia-API.git
   cd Printopia-API
   ```

2. **Create the PostgreSQL Database:**
   ```sql
   CREATE DATABASE printopia;
   ```

3. **Build the Application:**
   ```bash
   mvn clean install
   ```

4. **Run the Application:**
   ```bash
   mvn spring-boot:run
   ```
   *The server will start on `http://localhost:8080`.*

## 📖 API Documentation

Once the server is running, you can access the interactive Swagger UI to explore and test the endpoints manually:

👉 **[Swagger UI: http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

## 🧪 Testing

To run the unit tests for the service layer:
```bash
mvn test
```

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.
