# PokeDiary — A Pokémon-Inspired Wellbeing Diary

A desktop wellbeing application built with Java and JavaFX, combining daily task management, journaling and emotion tracking with a Pokémon-inspired companion system. PokeDiary provides users with a personal space to organize their tasks, record their thoughts and interact with different application features.

## What this does

1. Allows users to create an account and access their personal space.
2. Provides a journal to write and browse personal entries.
3. Allows users to record their mood through an emotion-selection interface.
4. Provides a task management system with difficulty levels and task history.
5. Integrates a Pokémon companion system connected to task progress.
6. Includes an inventory and shop where users can obtain Pokémon-related items and accessories.

## Screenshots

### Home screen

![PokeDiary home screen](screenshots/homescreen.png)

### Journal and mood tracking

![PokeDiary journal and mood tracking](screenshots/journal.png)

### Inventory

![PokeDiary inventory](screenshots/inventory.png)

## Tech stack

| Technology | Purpose |
| --- | --- |
| Java | Application logic |
| JavaFX 17 | Graphical user interface |
| FXML | UI structure and layout |
| Maven | Dependency and build management |
| MySQL 8 | Relational database |
| JDBC / MySQL Connector/J | Database connectivity |

## Requirements

- JDK 17 or newer
- MySQL 8.0 or newer
- Maven (or the included Maven Wrapper)
- Internet access for the first build to download dependencies

## Database setup

The application uses a MySQL database named `pokediary`.

The database schema is provided in `database/schema.sql`. It defines the tables and relationships required by the application, as well as the initial catalogue data and a task-related trigger.

Create the database:

```sql
CREATE DATABASE pokediary CHARACTER SET utf8mb4;
```

Then execute `database/schema.sql` against the `pokediary` database.

### Database configuration

Create a copy of `src/main/resources/config.example.properties` in the same directory and name it `config.properties`.

Update it with your local MySQL credentials:

```properties
db.host=localhost
db.port=3306
db.name=pokediary
db.user=your_username
db.password=your_password
```

The application loads its database connection settings from this file. You can use a dedicated MySQL account rather than the root account.

**Note:** `config.properties` is excluded from version control to avoid publishing local credentials. Do not commit this file or real database passwords.

## Usage

Once the database has been configured, run the application from the project root using the Maven Wrapper:

**Windows:**

```powershell
.\mvnw.cmd clean javafx:run
```

**macOS / Linux:**

```bash
./mvnw clean javafx:run
```

## Project structure

```text
pokediary/
├── database/
│   └── schema.sql
├── screenshots/
│   ├── homescreen.png
│   ├── journal.png
│   └── inventory.png
├── src/
│   └── main/
│       ├── java/
│       └── resources/
│           ├── config.example.properties
│           └── fxml/
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Project context

PokeDiary was developed as a student team project, combining Java application development, relational database design and graphical user interface development. The project also involved user-experience design and was presented at the Girls in Mathematics and Computer Science Day.
