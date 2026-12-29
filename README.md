# MovieFlix Notification System

**Student Name:** Abdallah Alabra  
**Student ID:** [202411638]  

## Design Pattern Used
**Observer Design Pattern** – Used to notify subscribed users whenever a new movie is uploaded in their favorite genres (`Thriller`, `Horror`, `Comedy`).

## Files
- `Subject.java` – Interface for managing genre subscriptions and notifications.
- `Observer.java` – Interface for receiving movie updates.
- `MovieFlix.java` – Main platform class that stores subscribers per genre and triggers notifications on movie upload.
- `User.java` – Represents a user who receives notifications.
- `Main.java` – Test class demonstrating subscribing, unsubscribing, and uploading movies.
- `uml-diagram.png` – UML Class Diagram of the system.
