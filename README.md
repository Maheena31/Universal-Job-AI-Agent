# Universal AI Job Agent

A full-stack job management application designed to help job seekers search for job opportunities, manage resumes, and track their job applications in one place.

## 📌 Project Overview

Job seekers often use multiple platforms to search for jobs, manage resumes, and maintain application records. Managing this information separately makes it difficult to organize job-search activities and monitor application progress.

The **Universal AI Job Agent** aims to simplify this process by bringing important job-search activities together in a single application.

## 🎯 Objectives

- Simplify job searching across different career portals.
- Provide a centralized place to manage resume information.
- Maintain job application records.
- Monitor application progress through different statuses.
- Provide a user-friendly dashboard for job seekers.

## ✨ Key Features

- **User Authentication:** User registration and login.
- **Job Search:** Browse and search available job opportunities.
- **Career Portals:** Access external career and recruitment websites.
- **Resume Management:** Manage resume-related information.
- **Application Tracking:** Add and manage job application details manually.
- **Dashboard:** View job-search and application information in one place.
- **User Settings:** Manage account-related settings.

## 🛠️ Technologies Used

### Frontend
- React.js
- JavaScript
- HTML5
- CSS3
- Vite
- React Router
- Lucide React

### Backend
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- REST APIs
- Maven

### Database
- PostgreSQL

### Development Tools
- IntelliJ IDEA
- Visual Studio Code
- Postman
- Git and GitHub

## 🏗️ Project Architecture

The application follows a three-layer architecture:

1. **Frontend:** React application responsible for the user interface and user interactions.
2. **Backend:** Spring Boot application responsible for business logic, REST APIs, authentication, and data processing.
3. **Database:** PostgreSQL used to store user information, jobs, resumes, and application records.

Frontend communicates with the backend through REST APIs, and the backend interacts with PostgreSQL using Spring Data JPA.

## 📂 Project Structure

```text
Universal-Job-AI-Agent/
│
├── universal-job-agent-frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── App.jsx
│   │   └── main.jsx
│   ├── public/
│   ├── package.json
│   └── index.html
│
├── universal-job-agent-backend/
│   └── universal-job-agent-backend/
│       ├── src/
│       │   └── main/
│       │       ├── java/com/jobagent/
│       │       │   ├── config/
│       │       │   ├── controller/
│       │       │   ├── dto/
│       │       │   ├── entity/
│       │       │   ├── repository/
│       │       │   ├── security/
│       │       │   └── service/
│       │       └── resources/
│       ├── pom.xml
│       └── mvnw
│
├── .gitignore
└── README.md
```

## ⚙️ Installation and Setup

### Prerequisites

Make sure the following tools are installed:

- Java JDK 21
- Node.js and npm
- PostgreSQL
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/Maheena31/Universal-Job-AI-Agent.git
```

### 2. Backend Setup

Open a terminal and navigate to the backend directory:

```bash
cd Universal-Job-AI-Agent/universal-job-agent-backend/universal-job-agent-backend
```

Configure your PostgreSQL database credentials in the backend application configuration.

Run the backend using Maven Wrapper on Windows:

```bash
mvnw.cmd spring-boot:run
```

The backend runs at:

```text
http://localhost:8080
```

### 3. Frontend Setup

Open another terminal and navigate to the frontend directory:

```bash
cd Universal-Job-AI-Agent/universal-job-agent-frontend
```

Install dependencies:

```bash
npm install
```

Start the frontend:

```bash
npm run dev
```

The frontend runs at:

```text
http://localhost:5173
```

### 4. Verify Backend

Open the following endpoint in your browser:

```text
http://localhost:8080/api/health
```

A successful response confirms that the backend is running.

## 🔄 Application Workflow

1. User registers or logs into the application.
2. User accesses the dashboard.
3. User searches and explores job opportunities.
4. User manages resume information.
5. User records job applications.
6. User updates application statuses manually.
7. User views and manages job-search information through the dashboard.

## 🚀 Future Enhancements

- AI-powered job recommendations.
- Resume analysis and skill matching.
- Automated job application tracking.
- Advanced job recommendation algorithms.
- Integration with additional job portals.

## 👩‍💻 Developers

**Maheena**
**Pavithra**

GitHub: [@Maheena31](https://github.com/Maheena31)
GitHub: [@pavithra-pavi-k](https://github.com/pavithra-pavi-k)

## 📄 License

This project is developed for educational and portfolio purposes.
