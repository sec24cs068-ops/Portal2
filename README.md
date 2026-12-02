# Online Job & Internship Portal - Backend

Spring Boot 3.3 | Java 21 | MySQL | Maven | JWT + BCrypt

## How to run
1. Install Java 21, Maven and MySQL. Start MySQL.
2. Open `src/main/resources/application.properties` and put your MySQL password in `spring.datasource.password`.
3. In this folder run: `mvn spring-boot:run`
4. Tables are created automatically. A default admin is created on first start:
   `admin@jobportal.com` / `Admin@123` (change it before the final demo).
5. Test with Postman using the blue/white guide. Log in at `POST /api/auth/login`, copy the `token`,
   then use Authorization -> Bearer Token.

## Who owns what
MINE = Pavya's admin module. SHARED = belongs to the team; I wrote a working version so everything runs.
Replace these with your teammates' real files and keep the same field names, or tell me what differs.

| File (under src/main/java/com/jobportal/) | Owner | Why it is needed |
|---|---|---|
| controller/AdminController | MINE | Dashboard stats API |
| controller/AdminJobController | MINE | Job CRUD for admin |
| controller/AdminInternshipController | MINE | Internship CRUD for admin |
| controller/AdminApplicationController | MINE | View applications, update status |
| service/AdminService, AdminJobService, AdminInternshipService, AdminApplicationService | MINE | Business logic and validation rules |
| dto/DashboardStatsDTO, JobRequestDTO, InternshipRequestDTO, ApplicationStatusDTO, ApplicationResponseDTO | MINE | Shapes of request/response JSON |
| exception/GlobalExceptionHandler, ResourceNotFoundException | MINE (share it) | Clear 400/404 messages |
| config/SecurityConfig | SHARED | Admin-only and student-only rules, 401/403 replies, CORS |
| config/JwtUtil, JwtFilter, CustomUserDetailsService | SHARED | Login token creation and checking |
| config/DataInitializer | SHARED | Creates the first admin |
| controller/AuthController, dto/LoginRequest, RegisterRequest | SHARED | Login and student sign-up |
| entity/User, Job, Application, Role, JobType, ApplicationStatus | SHARED | Database tables (one jobs table for jobs and internships) |
| repository/UserRepository, JobRepository, ApplicationRepository | SHARED | Database access (I added the count methods I need) |
| controller/PublicJobController | SHARED | Public job list for the student pages |
| controller/StudentApplicationController, service/StudentApplicationService | SHARED | Student applies with PDF resume; sees status |
| frontend-fix/application.js | SHARED (frontend) | Replaces localStorage with real API calls |

## Agree with the team before merging
- Entities: if User/Job/Application already exist, keep theirs and add only missing fields.
- Application status values: APPLIED, UNDER_REVIEW, SHORTLISTED, SELECTED, REJECTED (frontend now maps them to labels).
- Job table also holds internships (jobType = INTERNSHIP), with extra columns stipend and duration.
- Only the admin account can be ADMIN; public register always creates STUDENT.
- Login page must store the token: localStorage.setItem("token", data.token).
- Do not commit real passwords or the JWT secret to Git.
