# Supply Chain Management Dashboard

A comprehensive real-time Supply Chain Management Dashboard built with Spring Boot backend and React.js frontend, featuring inventory tracking, order management, supplier management, real-time updates, and advanced analytics.

## Technology Stack

- **Backend**: Spring Boot 3.2.x (Java 17+)
- **Frontend**: React.js 18.x with TypeScript
- **Database**: PostgreSQL (production), H2 (development)
- **Real-time**: WebSocket
- **Authentication**: JWT

## Features

- ✅ Real-time dashboard with live metrics
- ✅ Inventory management with multi-warehouse support
- ✅ Order management and tracking
- ✅ Supplier management and performance tracking
- ✅ Product catalog management
- ✅ Shipment tracking
- ✅ Real-time notifications
- ✅ Reporting and analytics
- ✅ User management with role-based access control
- ✅ JWT authentication

## Project Structure

```
supply-chain-dashboard/
├── backend/          # Spring Boot backend
└── frontend/         # React.js frontend
```

## Getting Started

### Prerequisites

- Java 17+
- Node.js 18+
- PostgreSQL 15+ (optional, H2 for development)
- Maven 3.8+

### Backend Setup

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Backend will run on `http://localhost:8080`

### Frontend Setup

```bash
cd frontend
npm install
npm start
```

Frontend will run on `http://localhost:3000`

## API Documentation

Once the backend is running, access Swagger UI at:
`http://localhost:8080/swagger-ui.html`

## License

MIT

