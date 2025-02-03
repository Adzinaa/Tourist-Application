# Project 2025 - Tourist Application

**Purpose**: managing a set of museums and their itineraries and coordinating groups

## Functionality
- Each museum has its own itinerary, which must be followed.
- Groups of 10 people are formed, and each group is assigned a guide.
- Members can be added or removed from groups.
- Guides can be replaced, but the guide must always be a professor; otherwise, an error will occur.
- Each museum is stored in a database that manages all of them.
- The database ensures that no multiple instances of museums exist.
- If the timetable of a specific museum is changed, all guides will be notified.
## Design Patterns Used
- **Singleton Design Pattern**:
  - implemented in the _Database_ class
  - _Purpose_:
    - prevent multiple instances
- **Observer Design Pattern**:
  - implemented in the _Museum_ class
  - _Purpose_:
    - managing notifications related to events in the museum
    - all guides registered as "observers" will be notified of events happening in the museum they belong to
- **Factory Design Pattern**:
  - used in several classes
  - implemented in _PersonFactory_
  - _Purpose_:
    - create Person objects in a flexible manner
    - readability in the code
    - whenever a new person is added (AddGuide/AddMember), a new instance of the person is created based on the value assigned to the job parameter (teacher/student)
- **Command Design Pattern**:
  - implemented in the _BaseCommand_ class and the _Command_ interface
  - _Purpose_:
    - defines a common interface for all commands
    - each command (AddGuide, AddMember, etc.) extends the same class and implements its own logic, but follows the same structure
    - separating the command execution logic from the rest of the application, allowing easy expansion
    - uses the Command interface and the BaseCommand abstract class for modeling commands
- **Strategy Design Pattern**:
  - implemented in the _parsers_ package
  - _Purpose_:
    - define a flexible strategy for parsing data
    - allows easy modification of parsing behavior
    - each strategy implements the _ParsingStrategy_ interface and contains specific parsing logic for a type of object (museum, location, person)
