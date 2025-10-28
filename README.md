# AI Supervisor — Backend Assessment (Phase 1)

1) AI Supervisor — Phase 1

Backend Assessment Submission
Built by Rajeev Ranjan Prasad

2) Overview

This project implements the AI Supervisor system (Phase 1) as described in the company assessment document.
It simulates a Human-in-the-Loop AI workflow where:

The AI agent maintains a knowledge base of Q&A.

* When a customer query arrives:

    * If the answer exists → the system replies immediately.

    * If not → it creates a Help Request for a Supervisor.

* The Supervisor reviews pending requests, responds, and the AI automatically learns that new answer.

* This submission focuses entirely on the backend logic, implemented using Spring Boot 3 + Java 17 + H2 database.

3) Tech Stack

| Layer        | Technology                  |
| :----------- | :-------------------------- |
| Language     | Java 17                     |
| Framework    | Spring Boot 3.5.7           |
| Database     | H2 (in-memory)              |
| ORM          | Spring Data JPA + Hibernate |
| Build Tool   | Maven                       |
| Lombok       | For boilerplate reduction   |
| REST Testing | Postman / cURL              |

4) How to Run the Application

# 1. Build
mvn clean package

# 2. Run
java -jar target/ai-supervisor-0.0.1-SNAPSHOT.jar
The application runs on http://localhost:8080

H2 Console:
http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:aisupervisordb
User: sa Password: (blank)

5) API Endpoints

1️⃣ Knowledge Base APIs

| Method | Endpoint            | Description                      |
| :----- | :------------------ | :------------------------------- |
| GET    | /api/knowledge-base | Fetch all stored Q&A.            |
| POST   | /api/knowledge-base | Add a new question-answer entry. |

Example – Add Knowledge:

curl -X POST http://localhost:8080/api/knowledge-base  -H "Content-Type: application/json"  -d '{"question":"What are your salon timings?","answer":"We are open from 10 AM to 8 PM daily."}'

6) Help Request APIs

| Method | Endpoint                         | Description                                   |
| :----- | :------------------------------- | :-------------------------------------------- |
| POST   | /api/help-requests               | Create a new help request (AI cannot answer). |
| GET    | /api/help-requests/pending       | List all pending requests for the supervisor. |
| POST   | /api/help-requests/{id}/response | Supervisor responds to a specific request.    |

Example – Create Help Request:

curl -X POST http://localhost:8080/api/help-requests  -H "Content-Type: application/json"  -d '{"question":"Do you offer bridal makeup?"}'

Example – View Pending Requests:

curl -X GET http://localhost:8080/api/help-requests/pending

Example – Supervisor Response:

curl -X POST http://localhost:8080/api/help-requests/1/response  -H "Content-Type: application/json"  -d '{"answer":"Yes, we offer bridal makeup packages including hairstyling and pre-wedding facials."}'

7) Workflow Summary

* Customer asks question → creates HelpRequest (status = PENDING).

* Supervisor views pending → responds with answer.

* System updates record → marks RESOLVED + adds to KnowledgeBase.

* AI learns automatically for future queries.

8) Phase 1 Delivery Scope

| Module                     | Implemented | Notes                      |
| :------------------------- | :---------- | :------------------------- |
| Knowledge Base management  | ✔           | CRUD Q&A entries           |
| Help Request lifecycle     | ✔           | Pending → Resolved         |
| Supervisor response flow   | ✔           | Auto-learns answers        |
| REST API integration       | ✔           | Tested with Postman / cURL |
| Phase 2 (Live interaction) | ✖           | For later discussion only  |

9) Project Structure

src/main/java/com/frontdesk/aisupervisor
 ├── controller
 │    ├── KnowledgeBaseController.java
 │    └── HelpRequestController.java
 ├── model
 │    ├── KnowledgeBase.java
 │    └── HelpRequest.java
 ├── repository
 │    ├── KnowledgeBaseRepository.java
 │    └── HelpRequestRepository.java
 ├── service
 │    ├── KnowledgeBaseService.java
 │    └── HelpRequestService.java
 └── AiSupervisorApplication.java

10) Assessment Criteria Mapping

| Assessment Requirement                   | Implemented In                                 | Status     |
| :--------------------------------------- | :--------------------------------------------- | :--------- |
| Maintain AI knowledge base               | KnowledgeBaseController + KnowledgeBaseService | ✅ Done     |
| Create help request when AI doesn’t know | HelpRequestController#create                   | ✅ Done     |
| View unresolved (pending) requests       | HelpRequestController#getPending               | ✅ Done     |
| Supervisor responds to help request      | HelpRequestController#respond                  | ✅ Done     |
| Automatically add new knowledge          | HelpRequestService#respondToRequest            | ✅ Done     |

11) Submission Notes

* Runs independently (no external DB required).

* All APIs tested using cURL and Postman.

* Implements full Phase 1 backend behavior exactly as described in the assessment PDF.

* Clean architecture, modular structure, and auto-learning flow implemented.

Submitted by:
Rajeev Ranjan Prasad
Engineering Intern at PayU Payments Pvt. Ltd.
Email: rajeevranjanprasad750@gmail.com
Contact no: +91 7079369859
