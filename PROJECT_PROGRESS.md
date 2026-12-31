# Health & Fitness Tracker — Project Progress

## Project goal
Build a full-stack fitness tracker with personal accounts, goals, workout and meal
tracking, plans, recommendations, progress charts, and reminders. Wearable
integration is optional if time permits.

## Stack and layout
- Frontend: Angular 22, TypeScript, Bootstrap, CSS, standalone components,
  signals, routing and HttpClient.
- Backend: Java 25, Spring Boot 4.2.1, Maven Wrapper, Spring Web and Spring Data JPA.
- Database: Oracle Free, service `freepdb1`, project schema `FITNESS_TRACKER`.
- Repository: GitHub `abdosayem/Health_Fitness_Tracker`, branch `main`.
- `backend/` contains the Spring Boot application.
- `frontend/` contains the Angular application.
- The root README and this progress file document the project.

## Completed and verified
- [x] Installed and checked Java, Node.js, npm, Angular CLI and Git.
- [x] Created the GitHub repository and merged the initial branches into `main`.
- [x] Created Spring Boot and connected it to Oracle using JPA.
- [x] Created Angular, installed Bootstrap and configured routing.
- [x] Tested Angular-to-Spring communication using `/api/hello`.
- [x] Created the Dashboard layout, sidebar, summary cards and progress empty state.
- [x] Created the Fitness Goals page and added it to the sidebar.
- [x] Added a goal form with suggestions, custom names, target value, unit and date.
- [x] Added automatic unit suggestions for known goal names.
- [x] Tested saving a goal in Oracle and checked the saved rows with SQL.
- [x] Added duplicate detection and a message in Angular for duplicate goals.
- [x] User reported the duplicate handling works and pushed the latest milestone.

## Backend details
- `AppUser` maps to `APP_USERS`.
- `FitnessGoal` maps to `FITNESS_GOALS`, with a many-to-one user relationship
  through `USER_ID`.
- Oracle sequences `APP_USER_SEQ` and `FITNESS_GOAL_SEQ` generate IDs.
- Goal package includes entity, repository, service, controller, request DTO
  and response DTO.
- The service maps requests to entities and entities to responses.
- Duplicate checks compare user, title, target value, unit and target date.
  Title and unit comparisons ignore case and surrounding spaces.
- The service serializes concurrent goal creation for the same user in a
  transaction and returns HTTP 409 for a matching goal.
- Existing duplicate rows were left untouched.

## Current API
- `GET /api/hello` was used for the initial connection test.
- `GET /api/goals/units` returns the available units.
- `POST /api/goals/preview` echoes a request without saving it.
- `POST /api/goals?userId=2` saves a goal for the local demo user.
- `GET /api/goals?userId=2` returns that demo user's goals.
- The demo user ID is temporary. Login and real user-specific access are not
  implemented yet. Do not treat this demo flow as the finished account system.

## Frontend status
- Dashboard and Goals routes are available, with the root route redirecting to Dashboard.
- Dashboard summary counts and progress content are still placeholders.
- The Goals form submits through the Angular FitnessGoal service.
- The form currently uses demo user ID 2 and displays success or duplicate messages.
- The saved-goal list has not yet been displayed on the page.

## Tests and local running
- Angular production build passed after the unit-suggestion and duplicate changes.
- The earlier Oracle persistence test passed, and a manually submitted goal
  was verified in Oracle.
- Two service unit tests passed for duplicate rejection and normal saving.
- An Oracle integration test for duplicate handling was added but was not
  verified by the assistant after the latest changes. Run it locally when
  the Oracle connection is available.
- Run Spring Boot from `backend` with `./mvnw.cmd spring-boot:run` in PowerShell
  (use `.\mvnw.cmd spring-boot:run` on Windows).
- Run Angular from `frontend` with `ng.cmd serve`.
- The backend runs on port 8080 and Angular on port 4200.
- The backend expects the local `DB_PASSWORD` environment variable.
  Never put the actual password in tracked files or this document.

## Remaining work
### Next milestone: accounts
- [ ] Create Login and Register Angular pages and routes.
- [ ] Complete account registration and login.
- [ ] Complete authentication and authorization before using real user data.
- [ ] Replace the temporary demo user ID flow with the signed-in user's context.

### Finish Fitness Goals
- [ ] Display saved goals in the Goals page using the existing GET endpoint.
- [ ] Connect the form and list to the completed account flow.
- [ ] Add editing and deletion where needed.
- [ ] Show real goal counts on the Dashboard.
- [ ] Verify duplicate handling against Oracle and test the complete flow.

### Other features
- [ ] Workout tracking and history.
- [ ] Meal tracking.
- [ ] Personalized plans and recommendations.
- [ ] Progress analytics and charts based on real data.
- [ ] Notifications and reminders.
- [ ] Optional wearable integration.
- [ ] End-to-end testing, final responsive design review and README instructions.

## Working agreement
- The student normally writes and runs the code to understand each step.
- Explain steps in Egyptian Arabic, one at a time.
- Edit project files only when explicitly requested.
- Follow the course's Angular, Bootstrap, Spring Boot and JPA structure.
- Keep this file updated after milestones and use it to resume in a new chat.
