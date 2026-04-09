# Quizzard

A full-fledged, real-time quiz application completely restructured around Object-Oriented Programming (OOP) architectures and driven tightly by the Spring Boot framework.

## What's inside

- **True OOP Design**: The application was fundamentally re-architected. Heavy reliance on strictly typed Domain Models (`Quiz`, `Player`, `Question`) ensuring deep data encapsulation.
- **Service & Controller Isolation**: Features robust abstraction separating API ingress (`QuizController`) from distinct business logic execution (`QuizService`).
- **Interactive Lobbies**: Students wait safely in a real-time lobby environment. The quiz formally launches to all student terminals the exact second the teacher kicks it off!
- **Universal Leaderboard**: Post-completion, players smoothly transition to a dynamic leaderboard that auto-polls and updates as their peers finally submit answers. 
- **Developer Accelerators**: The frontend dynamically supports a "Seed Data" sandbox feature allowing teachers/developers to instant-simulate testing flows without endless typing.

## How to run it

This project heavily relies on Maven & Spring Boot logic mapping. Launching the system requires simple native execution:

1. Open your terminal in this folder.
2. Run the newly integrated Spring boot command:
   ```bash
   mvn spring-boot:run
   ```
3. Open your browser and navigate to `http://localhost:8080`.

## Application Structure

- `model/`: Plain Java encapsulation objects strictly controlling game states (`Quiz.java`, `Player.java`).
- `service/`: Centralized business actions removing static state dependence (`QuizService.java`).
- `controller/`: Modern array of lightweight `@RestController` interfaces cleanly communicating via JSON (`QuizController.java`).
- `static/`: Standalone frontend HTML layers natively rendered.

Enjoy out-quizzing the room!
