# Engineering Evaluation Exercise

A hands-on exercise on an existing codebase. Fork this repository, run the tests, make the small fixes needed so tests pass, and submit the link to your fork. Expect to spend **60–120 minutes**.

---

## Rules

1. You **must** fork this repository and do all work in your fork.
2. You **must** create a branch named exactly: `candidate/<your-name>` (e.g. `candidate/jane-doe`).
3. You **must not** open pull requests to the upstream NextJenLabs repository.
4. You **must not** submit zip files; submit only the link to your fork (and branch).
5. You **must** keep changes minimal: no refactors, no reformatting sweeps.
6. You **must** run tests locally using the Maven Wrapper before submitting.
7. You **must** make at most **2 commits** in total on your branch.
8. You **must** fill in the **Candidate Notes** section below before submitting.
9. You **must** take a screenshot of all tests passing and submit it together with your fork link.

---

## What You Need

- **Java 17**
- **Git**
- Maven is **not** required; the Maven Wrapper is provided in `backend-java`.

---

## How to Run

From the repository root:

```bash
cd backend-java
```

**Tests**

- **Windows (PowerShell or CMD):** Use `.\mvnw.cmd test` (do not use `mvn test`).
- **macOS / Linux:** `./mvnw test`

From an IDE: run the JUnit test class `QuestionControllerTest` or the Maven goal `test`. All tests must pass before you submit.

**API (optional)**

- **Windows:** `.\mvnw.cmd spring-boot:run`
- **macOS / Linux:** `./mvnw spring-boot:run`

Or from an IDE: run the main class `ExerciseApplication`. The API is at http://localhost:8080. See `backend-java/README.md` for endpoints.

Maven install is **not** required; the project uses the Maven Wrapper in `backend-java`.

---

## Tasks

This exercise is test-driven. Run the test suite in `backend-java`, make **all tests pass** with minimal changes, and document your work in Candidate Notes. Do not refactor or reformat unrelated code.

---

## Submission

Submit the link to your fork and branch (e.g. `https://github.com/your-username/engineering-evaluation-exercise/tree/candidate/your-name`) and a **screenshot of all tests passing**. When ready, push to your fork: `git add .` / `git commit -m "Your message"` / `git push -u origin candidate/your-name`. Fill in the **Candidate Notes** section below before submitting.

---

## Auto-Reject Conditions

- Opened a PR to the upstream NextJenLabs repo
- Submitted zip files or code snippets instead of a fork link
- Branch name not exactly `candidate/<your-name>`
- More than 2 commits
- Refactoring or reformatting unrelated to making tests pass
- Missing Candidate Notes
- Missing screenshot of passing tests

---

## Candidate Notes (please fill in before submitting)

| Item | Your notes |
|------|------------|
| **Time spent** | 10 minutes |
| **What I changed** | Fixed case-insensitive city filtering in `getQuestionsByCity` and added response text validation in `createResponse` in `QuestionService.java`. |
| **What I deliberately did NOT change** | Did not perform any refactoring or reformatting of unrelated code as per the minimal change requirement. |
| **How I tested** | Ran the test suite using `./mvnw test`. |
| **AI usage** | Antigravity for identifying test failures and implementing minimal fixes. |

---

## Setup

### 1. Fork and clone

1. **Fork** this repository to your own GitHub account (use the "Fork" button on GitHub).
2. **Clone** your fork locally:
   ```bash
   git clone https://github.com/YOUR-USERNAME/engineering-evaluation-exercise.git
   cd engineering-evaluation-exercise
   ```
3. **Create your branch:**
   ```bash
   git checkout -b candidate/your-name
   ```
   Use your actual name, e.g. `candidate/jane-doe`.

### 2. Import the project

**IntelliJ IDEA**

- **File → Open** and select the **`backend-java`** folder (the Maven/Spring Boot module).
- **Open as Project** and wait for Maven to import.
- **File → Project Structure → Project** → set **Project SDK** to 17.

**Eclipse**

- **File → Import → Maven → Existing Maven Projects**, root directory **`backend-java`**.
- Project **Properties → Java Build Path** and **Java Compiler** → compliance 17.

**VS Code**

- **File → Open Folder** and select **`backend-java`**.
- Install **Extension Pack for Java** and **Spring Boot Extension Pack** if you use them.
- **Java: Configure Java Runtime** → JDK 17.
