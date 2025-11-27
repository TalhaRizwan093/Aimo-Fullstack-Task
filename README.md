# Aimo Park Fullstack Coding Assignment

## 📋 Project Overview

This application:

- Fetches random user data from [Random User API](https://randomuser.me/)
- Fetches random dog images from [Dog CEO API](https://dog.ceo/dog-api/)
- Aggregates both data sources into a single endpoint
- Displays users and their pets in a responsive grid layout
- **Multi-select country filtering** - Select one or multiple countries
- Handles Dog API's 50-image limit
- Specifies number of users (1-100)
- Handle access requests with a limit of 20 requests per minute
- Built with TypeScript and Tailwind CSS for type safety and modern styling

## Quick Start with Docker

The entire application can be started with a single command:

```bash
docker-compose up
```

Then open your browser and navigate to:

- **Frontend**: http://localhost:5173/
- **Backend API**: http://localhost:8080/api/users-with-pet

To stop the application:

```bash
docker-compose down

```

## API Endpoint

### GET `/api/users-with-pet`

Fetches users with their pet images.

**Query Parameters:**

- `count` (optional, default: 10, range: 1-100) - Number of users to fetch
  - *Note: Maximum limited to 100 for optimal performance and UI responsiveness*
- `nationality` (optional, multiple allowed) - Filter by country code (e.g., "FI", "NO", "SE")
  - Supports comma-separated values: `nationality=FI,SE,NO`

**Rate Limiting:**

- **20 requests per minute** per IP address

**Example Request:**

```bash
curl "http://localhost:8080/api/users-with-pet?count=5&nationality=FI"
```

**Example Response:**

```json
[
  {
    "id": "7145588T",
    "gender": "male",
    "country": "FI",
    "name": "Kaylie Greenfelder",
    "email": "Greenfelder@hotmail.com",
    "dob": {
      "date": "1968-03-29T05:26:03.876Z",
      "age": 57
    },
    "phone": "(743) 374-5564 x9928",
    "petImage": "https://images.dog.ceo/breeds/pariah-indian/image.jpg"
  }
]
```

## 💻 Running Locally (Without Docker)

### Backend

1. Navigate to Backend directory:

   ```bash
   cd Backend
   ```
2. Run with Maven:

   ```bash
   mvn spring-boot:run
   ```

   Backend will start on http://localhost:8080

### Frontend

1. Navigate to Frontend directory:

   ```bash
   cd Frontend
   ```
2. Install dependencies:

   ```bash
   npm install
   ```
3. Start development server:

   ```bash
   npm run dev
   ```
   Frontend will start on http://localhost:5173
