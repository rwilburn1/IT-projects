# Mobile App Services: JUnit 5 Unit Testing

Three in-memory back-end services for a mobile application (contacts, tasks and appointments), written in Java and tested against the customer's requirements with **109 JUnit 5 tests**.

## Services
| Service | Operations | Rules enforced |
|---|---|---|
| `ContactService` | Add, delete, update each field | Unique ID (max 10 characters), names max 10, phone exactly 10 digits, address max 30 |
| `TaskService` | Add, delete, update name and description | Unique ID (max 10 characters), name max 20, description max 50 |
| `AppointmentService` | Add, delete | Unique ID (max 10 characters), date not in the past, description max 50 |

## Design highlights
- Validation lives in the model classes, so the constructor and every setter apply the same rules
- IDs are `final`, so they can't change after creation
- `Appointment` copies `Date` objects on the way in and out, so outside code can't change a stored date and skip validation
- Records are stored in a `HashMap` keyed by ID

## Testing approach
| Class pair | Tests |
|---|---|
| `Contact` and `ContactService` | 52 |
| `Task` and `TaskService` | 31 |
| `Appointment` and `AppointmentService` | 26 |

- **Boundary value analysis**: values at each limit are accepted, and values one past it are rejected
- **Equivalence partitioning**: for example, a phone number that is too short, too long, or the right length but not all digits
- **Data integrity checks**: a rejected update leaves the original data unchanged
- **Defect check**: `final` was removed from the ID fields to confirm the tests fail when a defect is introduced

The [Testing Summary and Reflections](docs/Testing-Summary-and-Reflections.pdf) report explains the techniques and the reasoning behind them.

## Run the tests
Requires Java 11 or later and Maven.
```bash
mvn test
```

## Skills demonstrated
Java, JUnit 5, Maven, requirements-based test design, black-box and white-box testing, input validation and defensive copying.

---
Completed for CS 320: Software Testing, Automation, and Quality Assurance at Southern New Hampshire University.
