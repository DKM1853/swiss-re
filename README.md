A command-line tool that analyses a company's organisational structure
and reports salary and reporting line issues.

## How to Build

Make sure you have Java 17 and Maven installed, then run:

    mvn clean package

This creates the jar file at: target/swissRe-0.0.1-SNAPSHOT.jar

## How to Run

    java -jar target/swissRe-0.0.1-SNAPSHOT.jar <path-to-csv-file>

Example:

    java -jar target/swissRe-0.0.1-SNAPSHOT.jar C:/Users/Dell/Downloads/data.csv

## CSV File Format

The input CSV must have a header row with these columns:

    Id,firstName,lastName,salary,managerId

- CEO row must have an empty managerId column
- All other rows must have a valid managerId