# Calculator Library with JUnit 5

A small calculator library (add, subtract, multiply, divide) tested with JUnit 5.
Coverage is measured with the JaCoCo Maven plugin.

## Features
- add, subtract, multiply, divide
- divide throws IllegalArgumentException when dividing by zero
- 15 unit tests covering normal and edge cases
- 100% code coverage

## How to Run
Run the tests:

    mvn test

The coverage report is created at:

    target/site/jacoco/index.html

Open that file in a browser to see the coverage percentage.

## Coverage Report

![Coverage Report](coverage.png)

## Author
Vedant Deshmukh
