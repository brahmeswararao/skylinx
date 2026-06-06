# Skylinxs — Sample Spring Boot 3.3 + Spring AI (Java 21) Microservices

This repository contains a minimal, runnable example of two Spring Boot microservices (Java 21) demonstrating:
- Ticket booking CRUD + an AI-powered itinerary summary (Spring AI with OpenAI)
- Scheduler service that runs simple internal jobs (no external weather dependency)

Note on requested versions
- Spring 4.x is not compatible with Java 21/26 and cannot use Spring AI. This project uses Spring Boot 3.3.x (Spring Framework 6.1+) and Java 21, which is compatible with Spring AI 1.0.x.
- Java 26 is not yet officially supported by Spring Boot 3.3 at the time of writing. Use Java 21 for stability.

Project layout
- pom.xml (parent/aggregator; Maven)
- ticket-booking-service/ (port 8081)
  - H2 in-memory DB, JPA, Validation
  - Spring AI (OpenAI) endpoint: POST /ai/itinerary/summarize
  - CRUD endpoints under /api/bookings
- scheduler-service/ (port 8083)
  - @EnableScheduling
  - Heartbeat every 15 minutes (first run after 10s); daily 9am reminder log

Prerequisites
- Java 21 (JDK 21)
- Maven 3.9+
- Optional: OpenAI API key for the AI endpoint

Build all modules
```
mvn -q -DskipTests clean package
```

Run services (in two terminals)
- Ticket Booking Service (port 8081)
```
mvn -pl ticket-booking-service spring-boot:run
```
- Scheduler Service (port 8083)
```
mvn -pl scheduler-service spring-boot:run
```

Set OpenAI API key (required only for AI endpoint)
- Windows PowerShell
```
$env:OPENAI_API_KEY="sk-..."
```
- macOS/Linux
```
export OPENAI_API_KEY="sk-..."
```

Quick checks
1) Create a booking
```
curl -X POST http://localhost:8081/api/bookings \
  -H "Content-Type: application/json" \
  -d '{"passengerName":"Alex","fromCity":"Berlin","toCity":"Paris","departureTime":"2026-06-07T14:30:00Z","seat":"12A"}'
```
2) List bookings
```
curl http://localhost:8081/api/bookings
```
3) Ask AI to summarize (requires OPENAI_API_KEY)
```
curl -X POST http://localhost:8081/ai/itinerary/summarize \
  -H "Content-Type: application/json" \
  -d '{"passengerName":"Alex","fromCity":"Berlin","toCity":"Paris","departureTime":"2026-06-07T14:30:00Z","seat":"12A","question":"Any baggage rules?"}'
```
- If the key is missing, you will receive HTTP 503 and a helpful message.

Configuration highlights
- ticket-booking-service/src/main/resources/application.properties
  - H2 in-memory DB, JPA auto DDL, H2 console, Spring AI OpenAI settings
- scheduler-service/src/main/resources/application.properties
  - Port (8083)

Troubleshooting
- Ensure Java 21 is used: `java -version`
- If AI endpoint fails with 503, set OPENAI_API_KEY in your environment

License
- For demo purposes only.
