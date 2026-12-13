# LostLink – Campus Lost and Found System

A Java + Spring Boot campus lost-and-found portal. Students can report lost/found belongings, search listings, submit recovery claims, and track claim outcomes. Administrators can review claims and update item status.

## Features
- Student registration, secure login and logout (BCrypt password hashing)
- Report a lost item or an item that has been found
- Search by keyword and filter by Lost / Found
- View item details and contact the reporter through the information they choose to share
- Submit claims for found items
- Admin dashboard to review claims and update item status
- H2 database for a zero-configuration local prototype
- Responsive interface and Docker deployment support

## Technology
- Java 17, Spring Boot 3.4, Spring MVC
- Thymeleaf, HTML and CSS for the interface
- Spring Data JPA, H2 database
- Spring Security

## Run locally
1. Install **JDK 17** and **Maven 3.8+**.
2. Open a terminal in the folder containing `pom.xml`.
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. Open http://localhost:8080

The H2 database is stored in `./data/lostlink` and created automatically.

## Demo administrator
- Email: `admin@lostlink.local`
- Password: `LostLink@123`

Change this password before sharing a public deployment. The demo admin is created automatically only when no account with that email exists.

## Deploy on Render
1. Push this entire project to a GitHub repository.
2. In Render, choose **New → Blueprint** and select the repository (or choose **New → Web Service → Docker**).
3. Render detects the included `render.yaml` / `Dockerfile`; deploy.
4. For data to survive redeploys, attach a persistent disk and configure the H2 file path to a mounted directory. The free instance filesystem may be ephemeral, so do not treat the default deployment database as permanent storage.

## GitHub folder structure (important)
Do **not** select all files inside `src` and upload them as a flat batch. Extract this ZIP, open the extracted `LostLink-Campus-Lost-and-Found` folder, then upload/drag the **whole folder contents while preserving directories** using GitHub's web upload. If your browser/GitHub upload flattens directories, use GitHub Desktop: **Add an Existing Repository** → select the extracted project folder → commit → Publish repository. GitHub Desktop preserves the folder structure.

## Project structure
```text
LostLink-Campus-Lost-and-Found/
├── src/
│   ├── main/
│   │   ├── java/edu/nie/lostlink/
│   │   │   ├── LostLinkApplication.java
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   └── repository/
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── templates/
│   │       └── static/css/
│   └── test/
├── pom.xml
├── Dockerfile
├── render.yaml
└── README.md
```

## Notes
- This is a working academic prototype, not a production campus identity system.
- The H2 database is ideal for a demo. For a long-lived public deployment, use a managed PostgreSQL database and persistent image storage.
- Item photos are represented by an optional image URL in this prototype; avoid entering private or sensitive information.
