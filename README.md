# B-Tech Deals

A full-stack e-commerce web application built with Java Servlets and vanilla JavaScript, featuring user authentication, a product catalog, shopping cart, checkout with a simulated Razorpay payment flow, and order management.

## Live Demo

- **Frontend:** https://btech-deals-frontend.onrender.com
- **Backend API:** https://btech-deals-backend.onrender.com/backend/products

> Note: The backend runs on Render's free tier, which spins down after 15 minutes of inactivity. The first request after idle time may take 30-60 seconds to respond while the server wakes up.

## Features

- **User Authentication** — Signup and login with session-based auth
- **Product Catalog** — Browse tech products with images, prices, and descriptions
- **Shopping Cart** — Add, view, and remove items from cart
- **Checkout** — Address, phone, and simulated Razorpay card payment flow
- **Order Management** — Order placement and order history
- **CORS-enabled REST API** — Clean separation between frontend and backend

## Tech Stack

**Backend**
- Java Servlets (Jakarta EE)
- Apache Tomcat 10.1
- MySQL (JDBC) — hosted on Aiven
- Docker (containerized deployment)

**Frontend**
- HTML, CSS, JavaScript (vanilla, no frameworks)
- Fetch API for backend communication

**Deployment**
- Backend: Render (Docker Web Service)
- Frontend: Render (Static Site)
- Database: Aiven (managed MySQL)

## Project Structure
btech-deals/
├── Dockerfile # Multi-stage build: compiles servlets, packages with Tomcat
├── backend/
│ ├── src/
│ │ ├── dao/ # Data access objects (Cart, Order, Product, User)
│ │ ├── model/ # Data models
│ │ └── servlet/ # Servlets (auth, cart, orders, products) + CORS filter
│ ├── lib/ # JDBC driver, servlet API
│ └── WebContent/
│ └── WEB-INF/
│ └── web.xml # Servlet mappings
└── frontend/
├── css/ # Stylesheet
├── js/ # Client-side logic
├── images/ # Product images
└── *.html # Pages (index, login, signup, cart, checkout)## Getting Started (Local Development)

### Prerequisites
- JDK 17+
- Apache Tomcat 10.x
- MySQL 8.x/9.x (or a free Aiven MySQL instance)
- A code editor with Live Server support (e.g. VS Code)

### Database Setup

1. Create the database and required tables (`users`, `products`, `cart`, `orders`).
2. Set the following environment variables before starting Tomcat:
```bash
   export DB_URL="jdbc:mysql://<host>:<port>/<database>?sslMode=REQUIRED&serverTimezone=UTC"
   export DB_USER="<your-db-user>"
   export DB_PASSWORD="<your-db-password>"
```

### Running the Backend

1. Compile the servlets:
```bash
   cd backend
   javac -cp "lib/jakarta.servlet-api.jar:lib/mysql-connector-j-9.7.0.jar" -d <tomcat-webapps-path>/backend/WEB-INF/classes src/dao/*.java src/model/*.java src/servlet/*.java
```
2. Copy `WebContent/WEB-INF/web.xml` and JSP files into your deployed app's folder.
3. Start Tomcat (with the environment variables above set in the same session).
4. Backend runs at `http://localhost:8080/backend`

### Running with Docker (alternative)

```bash
docker build -t btech-deals-backend .
docker run -p 8080:8080 \
  -e DB_URL="jdbc:mysql://<host>:<port>/<database>?sslMode=REQUIRED&serverTimezone=UTC" \
  -e DB_USER="<your-db-user>" \
  -e DB_PASSWORD="<your-db-password>" \
  btech-deals-backend
```

### Running the Frontend

1. Open the `frontend` folder in VS Code.
2. Right-click `index.html` → **Open with Live Server**.
3. Update the API base URL in the `frontend/js/*.js` files to point to your local backend if testing locally (`http://localhost:8080`).

## API Endpoints

| Endpoint | Method | Description |
|---|---|---|
| `/signup` | POST | Register a new user |
| `/login` | POST | Authenticate a user |
| `/products` | GET | Fetch product listings |
| `/api/products` | GET | Product data (API format) |
| `/cart` | GET/POST | View/manage cart |
| `/api/cart` | POST | Add item to cart |
| `/api/cart/remove` | POST | Remove item from cart |
| `/orders` | GET/POST | View/place orders (includes address & phone) |

## Notes

- This project is for learning/portfolio purposes.
- Database credentials are managed via environment variables, not hardcoded in source.
- Product images are sourced from free stock photo sites for demo purposes.
- Payment processing is simulated (no real Razorpay integration or real transactions).

## License

This project is open source and available for educational use.
