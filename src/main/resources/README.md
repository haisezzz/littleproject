# Leisure Center Management System
 
## Purpose
This is a console-based management system for a leisure center, responsible for handling **members**, **activities**, and **bookings**.
 
The program is built using object-oriented programming principles and persists data using a SQLite database, meaning data is retained across sessions.
 
## Functional scope
The system supports:
 
- Registering a new member
- Creating an activity (Yoga, Swimming, or Climbing)
- Viewing all members
- Viewing all activities with capacity and price
- Creating a booking (member + activity)
- Cancelling a booking
- Deleting an activity and its associated bookings
- Searching for members and activities by name
## Program structure
 
```
littleproject/
├── Main.java
├── classes/
│   ├── Activity.java
│   ├── Member.java
│   ├── Booking.java
│   ├── Repository.java
│   └── activities/
│       ├── YogaAct.java
│       ├── SwimmingAct.java
│       └── ClimbingAct.java
├── interfaces/
│   └── Bookable.java
├── exceptions/
│   └── ActivityFullException.java
└── database/
    ├── DatabaseManager.java
    ├── MemberDAO.java
    ├── ActivityDAO.java
    └── BookingDAO.java
```
 
## OOP Concepts
 
### Encapsulation
All fields across `Member`, `Activity`, and `Booking` are private. Access is controlled through getters and setters. For example, `Member` exposes `getName()`, `getEmail()`, and `getAge()` without allowing direct field access.
 
### Inheritance
`Activity` is an abstract class that defines the shared structure for all activity types. `YogaAct`, `SwimmingAct`, and `ClimbingAct` all extend `Activity` and inherit its fields (name, price, maxPpl, date) and shared methods such as `displayBasicInfo()`, `bookMember()`, and `cancelMember()`.
 
### Polymorphism
All three activity subclasses are stored in the same `Repository<Activity>` list. When iterating over activities, the program calls `getDescription()` and `performActivity()` on each one — Java resolves the correct implementation at runtime depending on the actual type of the object.
 
### Override
Each activity subclass overrides two methods from `Activity`:
- `performActivity()` — prints a type-specific message
- `getDescription()` — returns a description unique to that activity type
## Domain Model
 
### Member
Represents a registered member of the leisure center.
- `id` — auto-generated UUID (8-character short form)
- `name` — letters, spaces, hyphens and apostrophes only
- `email` — validated against a standard email pattern
- `age` — must be between 1 and 120
### Activity
Abstract base class for all activities.
- `id` — auto-incremented integer
- `name` — activity type name
- `maxPpl` — maximum number of participants
- `price` — fixed per activity type (Yoga: 60 DKK, Swimming: 50 DKK, Climbing: 70 DKK)
- `date` — validated to follow the format `dd-mm-yyyy`
- `participants` — list of booked members
### Booking
Links a member to an activity.
- `bookingId` — auto-incremented integer
- `member` — the booked member
- `activity` — the booked activity
- `dateTime` — timestamp of when the booking was created
### Repository\<T\>
A generic collection class used to store members, activities, and bookings in memory during a session. Uses a type parameter `T` to work with any of the three entity types.
 
## Interface
 
### Bookable
Implemented by `Activity`. Defines two methods:
- `bookMember(Member member)` — adds a member to the activity, throws `ActivityFullException` if full or member is already booked
- `cancelMember(Member member)` — removes a member from the activity
## Exception Handling
 
### ActivityFullException
A custom checked exception thrown when:
- An activity has reached its maximum capacity
- A member attempts to book an activity they are already registered for
All booking logic is wrapped in `try-catch` blocks in `Main`. Input validation (numbers, dates, names, emails) is handled with loops and `NumberFormatException` catches throughout.
 
## Database
 
Data is persisted using **SQLite** via the JDBC driver. The database file `leisurecenter.db` is created automatically on first run.
 
### Tables
- `members` — stores id, name, email, age
- `activities` — stores id, type, name, maxPpl, price, date
- `bookings` — stores bookingId, memberId, activityId, dateTime
### DAO Classes
Each entity has a dedicated Data Access Object:
- `MemberDAO` — save, loadAll, delete
- `ActivityDAO` — save, loadAll, delete
- `BookingDAO` — save, loadAll, delete, deleteByActivityId
`DatabaseManager` handles the connection and initializes the tables on startup.
 
## Dependencies
 
### External Dependencies
- `org.xerial:sqlite-jdbc:3.45.1.0` — SQLite JDBC driver (via Maven)
### Runtime
- Java 21
- Maven
## Current status
The system is fully functional with persistent storage.
- **Members**: Registration with input validation (name, email, age, UUID)
- **Activities**: Creation with category selection, date validation, and capacity limits
- **Bookings**: Create and cancel with duplicate booking prevention and capacity enforcement
- **Persistence**: All data is saved to and loaded from a SQLite database across sessions
- **Deletion**: Activities can be deleted with automatic cancellation of associated bookings