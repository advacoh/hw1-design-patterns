# HW 1 — Starter Project

Java 17 + JUnit 5, built with Maven.

```bash
mvn test
```

On the starter code, **9 tests pass and 11 fail**:

| Package     | Question | Passing now                          | Failing now (your job)         |
|-------------|----------|--------------------------------------|--------------------------------|
| `spookystays` | Q2     | 4 `ComplaintDesk` tests — keep them green | 2 `Handler` tests |
| `vending`   | Q4       | 5 existing-behaviour tests — keep them green | 2 `kick()` tests          |
| `bubbletea` | Q5       | —                                    | 4 `Drink` tests                |
| `spaceship` | Q6       | —                                    | 3 builder tests                |

Rules:
- Do not modify the files under `src/test`.
- Keep every public signature from the API Specification boxes in the assignment PDF.
- Staff will run additional hidden tests against those APIs.
- Methods that throw `UnsupportedOperationException("TODO ...")` are yours to implement.
