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

---

## Tasks

This exercise is test-driven. Run the test suite in `backend-java`, make **all tests pass** with minimal changes, and document your work in Candidate Notes. Do not refactor or reformat unrelated code.

---

## Auto-Reject Conditions

- Opened a PR to the upstream NextJenLabs repo
- Submitted zip files or code snippets instead of a fork link
- Branch name not exactly `candidate/<your-name>`
- More than 2 commits
- Refactoring or reformatting unrelated to making tests pass
- Missing Candidate Notes

---

## How to Run

From the repository root:

```bash
cd backend-java
```

**Tests**

- **Windows (PowerShell or CMD):** `.\mvnw.cmd test`
- **macOS / Linux:** `./mvnw test`

**API (optional)**

- **Windows:** `.\mvnw.cmd spring-boot:run`
- **macOS / Linux:** `./mvnw spring-boot:run`

Maven install is **not** required; the project uses the Maven Wrapper in `backend-java`.

---

## What You Need

- **Java 17**
- **Git**
- Maven is **not** required; the Maven Wrapper is provided in `backend-java`.

---

## Submission

Submit the link to your fork and branch (e.g. `https://github.com/your-username/engineering-evaluation-exercise/tree/candidate/your-name`). Setup details (fork, clone, import, run) are in [CANDIDATE_SETUP.md](CANDIDATE_SETUP.md).

---

## Candidate Notes (please fill in before submitting)

| Item | Your notes |
|------|------------|
| **Time spent** | |
| **What I changed** | |
| **What I deliberately did NOT change** | |
| **How I tested** | |
| **AI usage** | Tool(s) used and what you used them for (or "None") |
