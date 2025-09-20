# Object-Oriented Design Examples

Low Level Design Problems

## Quick Start

```bash
git clone <repo-url>

# Build all projects
./mvnw clean install

# Test a specific project
./mvnw -pl :vendingmachine -am clean test
./mvnw -pl :blackjack -am clean test
./mvnw -pl :tictactoe -am clean test

```

## Available Projects

| Project         | Command                                     |
| --------------- | ------------------------------------------- |
| ATM System      | `./mvnw -pl :atm -am clean test`            |
| Blackjack       | `./mvnw -pl :blackjack -am clean test`      |
| Elevator System | `./mvnw -pl :elevator -am clean test`       |
| File Search     | `./mvnw -pl :filesearch -am clean test`     |
| Grocery Store   | `./mvnw -pl :grocerystore -am clean test`   |
| Movie Ticket    | `./mvnw -pl :movieticket -am clean test`    |
| Parking Lot     | `./mvnw -pl :parkinglot -am clean test`     |
| Restaurant      | `./mvnw -pl :restaurant -am clean test`     |
| Shipping Locker | `./mvnw -pl :shippinglocker -am clean test` |
| Tic-Tac-Toe     | `./mvnw -pl :tictactoe -am clean test`      |
| Vending Machine | `./mvnw -pl :vendingmachine -am clean test` |


## Requirements

- **Java 17+** (Java 21 LTS recommended)

## Project Commands

```bash
# List all available projects (run from the parent pom directory)
./mvnw help:evaluate -Dexpression=project.modules -q -DforceStdout

# Build specific project
./mvnw -pl :vendingmachine -am clean package

# Test specific project
./mvnw -pl :vendingmachine -am clean test

# Build everything
./mvnw clean install

# Test everything
./mvnw clean test

```

## Running Tests

Tests are configured to always show output (stdout/stderr) and run every time (no caching). This makes it easier to see test results and debug issues.

```bash
# Run tests for a specific project
./mvnw -pl :vendingmachine -am clean test

# If you need to force re-run cached tests in other projects
./mvnw -pl :projectname -am clean test

```
