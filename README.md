# Stock Trades API – Technical Assessment

This is a back-end assessment. You will design and implement a REST API for a brokerage **Accounts & Trades Management** context: store and query stock trade transactions (buy/sell). The problem is deliberately under-specified so you make real design and trade-off decisions.

**Authoritative spec:** Observable API behaviour (paths, methods, status codes, request/response JSON) is defined in **[CONTRACT.md](CONTRACT.md)**. Your internal design is yours; the running service must match that contract and pass the **provided** verification tests.

---

## Technologies

- Java 17+
- Spring Boot 3.x
- Maven
- H2 (or another database of your choice; update `pom.xml` as needed)
- JUnit 5 or JUnit 4 (the provided verification suite may use JUnit 4)

---

## Time limit

**240 minutes (4 hours).** Prioritise correctness, clear structure, and documentation of your choices.

---

## Reviewers must be able to run your application

Your **`README.md` must** include **clear, step-by-step instructions** to **start the service locally** (exact commands), **which port** it listens on, and **how to reach the API** (including **base path** if not `/`). Document **build** and **`mvn clean test`** as well. **README that only explains tests and not how to run the app is not sufficient.**

---

## Immediate rejection (do not submit until these are satisfied)

Submissions that violate any of the following are treated as **failed** for assessment purposes:

| Requirement | Why |
|-------------|-----|
| **`APPROACH.md` missing** from the **repository root** | Required evidence of your design thinking |
| **`README.md` missing**, or **no clear instructions to run the application** (not only tests) | Reviewers cannot build, run, or fairly evaluate your service |
| **`mvn clean test` does not pass** | Correctness is verified by the **pre-defined** suite against **[CONTRACT.md](CONTRACT.md)** |
| **Verification tests removed, skipped, or disabled** to force a green build | The suite must run **as shipped** |

You should also verify the project **compiles** on a clean machine using **only** what your README lists (e.g. JDK + Maven).

---

## What you must deliver

**These deliverables MUST be included for the assessment to be considered.**

1. **Working API** that satisfies **[CONTRACT.md](CONTRACT.md)**.
2. **`README.md`** with **everything a reviewer needs**: prerequisites, **how to build**, **how to run the application** (see [Reviewers must be able to run your application](#reviewers-must-be-able-to-run-your-application)), **`mvn clean test`**, and **API base path** if not `/`.
3. **All provided verification tests passing** (`mvn clean test`). The test suite uses a configurable base path: set `assessment.api.base-path` in `src/test/resources/application.properties` if your API is not mounted at the root (e.g. use `assessment.api.base-path=/api` if your controllers use `/api/...`).
4. **`APPROACH.md`** at the repo root (see below).
5. **Unit tests** for the component that computes highest/lowest price (or equivalent business logic): normal case, no trades in range, and at least one edge case. Document briefly in **APPROACH.md** how you decided what to test.

**Optional but encouraged:** additional unit/integration tests beyond the items above. They **do not** replace the requirement that the **provided** verification suite passes.

### What to include in **APPROACH.md**

Keep it **specific to your solution** (generic filler hurts evaluation). **Do not** paste large chunks of `CONTRACT.md`. At minimum, cover:

- How you **structured** the application (layers, where validation and error handling live).
- **At least one significant trade-off** you made and why.
- **No-trades-in-range:** For the highest/lowest price-in-range behaviour, implement what **[CONTRACT.md](CONTRACT.md)** requires. In **APPROACH.md**, **justify** your reading of the contract if there is any ambiguity (client use cases, REST semantics, consistency with other endpoints).
- **Concurrency (if you address it):** If two requests try to create a trade with the same ID concurrently, describe how **exactly one** succeeds and the other gets a clear error (e.g. DB unique constraint, optimistic locking, application-level locking) and why you chose that approach.
- Brief note on **testing**: provided suite vs your own unit tests for price/aggregation logic.

---

## Problem and capabilities

You are building the back-end for a system that manages **stock trades**. Each trade represents a single buy or sell by a user for a given stock, with quantity, price, and timestamp.

Your API must support the following **capabilities** (exact URLs and JSON shape are defined in [CONTRACT.md](CONTRACT.md) for verification; you may choose your own internal design as long as you configure the test base path and implement the contract).

Use **RESTful** conventions, consistent JSON, and appropriate HTTP status codes. Validation and error responses should be clear and consistent.

---

## Optional requirements (determines skill level if implemented)

- **Concurrency:** Under concurrent requests, duplicate trade IDs must be handled safely: exactly one create succeeds, the other receives a clear error. Implement and document your approach in **APPROACH.md**.
- **No trades in range:** Implement the behaviour required by **CONTRACT.md** for “no trades in range” and justify your design choice in **APPROACH.md** if the contract allows interpretation.

---

## Verification and configurable base path

- The verification suite is in `src/test/java`. Until you implement the API, `mvn clean test` will fail (e.g. 404). Once your implementation matches the contract, all tests should pass.
- The suite uses the **API base path** from `src/test/resources/application.properties`:

  ```properties
  # Leave empty if your API is at the root (e.g. GET /trades).
  # If your API is under a prefix, set it here (e.g. /api).
  assessment.api.base-path=
  ```

- Ensure all contract endpoints (paths, methods, request/response shapes, status codes) match **[CONTRACT.md](CONTRACT.md)**. Run:

  ```bash
  mvn clean test
  ```

---

## Bonus and enhancing features

Additional work beyond the mandatory requirements will be taken into consideration when assessing your skill level. Examples include (but are not limited to):

- **Testing:** Extra test cases, edge-case coverage, integration tests, or property-based tests.
- **API enhancements:** Pagination for list endpoints, filtering, sorting, or versioning.
- **Operational readiness:** Dockerisation (e.g. Dockerfile or docker-compose), health or readiness endpoints, or structured logging.
- **Other improvements:** Validation (e.g. Bean Validation), API documentation (e.g. OpenAPI/Swagger), caching, or any other enhancement that demonstrates senior-level judgment.

These are optional; focus first on the mandatory deliverables. Any bonus features should be documented briefly (e.g. in **APPROACH.md** or a short README section) so reviewers can assess them.

---

## Submission

- Push to the **main** branch only (enforced by the provided git hook).
- Include only source code (no compiled/generated artifacts in the repo).
- Provide a complete, **runnable** API (per **README.md**), **passing `mvn clean test`**, **CONTRACT.md** satisfied, **APPROACH.md** as specified, and **no** tampering with the provided verification tests.

**Your solution will be reviewed for Java/Spring best practices, design, concurrency handling, and clarity of documentation.**
