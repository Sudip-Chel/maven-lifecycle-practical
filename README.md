# Maven Clean & Site Lifecycle Practical

## Clean Lifecycle
The Clean Lifecycle is responsible for cleaning the project by removing the target directory and previously generated build artifacts.

Phases:
- pre-clean
- clean
- post-clean

Command Used:
mvn clean

---

## Default Lifecycle
The Default Lifecycle handles project build, testing, and packaging.

Important Phases:
- validate
- compile
- test
- package
- install
- deploy

Commands Used:
mvn compile
mvn package

---

## Site Lifecycle
The Site Lifecycle generates project documentation.

Command Used:
mvn site

Generated documentation is available inside:
target/site/index.html
