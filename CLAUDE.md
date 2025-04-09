# CLAUDE.md - Java OCA Project Guidelines

## Build/Test Commands
- Build project: `./gradlew build`
- Run all tests: `./gradlew test`
- Run a single test: `./gradlew test --tests "_01hello.HelloWorldTest"` or any specific test class
- Run a specific test method: `./gradlew test --tests "_01hello.HelloWorldTest.testMain"`
- Clean build: `./gradlew clean build`

# Globale Regeln für alle Projekte

## Commit-Message-Format

```text
type: Kurze Beschreibung

Detaillierte Erklärung
- Änderung 1
- Änderung 2
- ...
- Änderung n
```

Verfügbare Types:

- `feat:` - Neue Features
- `fix:` - Bugfixes
- `docs:` - Dokumentationsänderungen
- `chore:` - Wartungsarbeiten
- `refactor:` - Code-Refactoring
- `test:` - Test-bezogene Änderungen

## Dokumentationsrichtlinien

### Sprache

- Dokumentation wird in Deutsch verfasst; dies gilt auch für JavaDoc
- Technische Begriffe bleiben in Englisch
- Konsistente Terminologie verwenden

### AsciiDoc Struktur

- Dokumentation unter `/docs` pflegen
- Hauptdokument: `index.adoc`
- Kapitel in separaten Dateien unter `/docs/chapters`
- Bilder unter `/docs/images` ablegen

### Diagramme

- Diagramme in PlantUML oder Mermaid erstellen
- Aussagekräftige Dateinamen wählen
- Diagramme mit Legende versehen

### Code-Beispiele

- Syntax-Highlighting verwenden
- Ausgabeformat angeben
- Beispiele müssen ausführbar sein
- Vollständige Befehle mit Parametern

### Versionierung

- Dokumentation wird mit Git versioniert
- Änderungen an der Dokumentation in separaten Commits
- Aussagekräftige Commit-Messages verwenden

### Formatierung

- Überschriften: AsciiDoc Level-System (=, ==, ===)
- Codeblöcke mit [source] kennzeichnen
- Wichtige Begriffe *fett* markieren
- Dateinamen und Befehle in `Monospace`

### Review-Prozess

- Dokumentation vor Commit reviewen
- Auf Vollständigkeit prüfen
- Rechtschreibung kontrollieren
- Links auf Gültigkeit prüfen


## Code Style Guidelines
- **Formatting**: Use 4-space indentation, UTF-8 encoding
- **Naming**: camelCase for methods/variables, PascalCase for classes, ALL_CAPS for constants
- **Imports**: Organize imports, avoid wildcard imports, remove unused imports
- **Documentation**: JavaDoc for classes and public methods with @param, @return tags
- **Error Handling**: Use specific exceptions, include meaningful error messages
- **Packages**: Use underscore-prefixed package naming (e.g., `_01hello`, `_23lambda`)
- **Testing**: JUnit 5 for tests, use assertions from org.junit.jupiter.api.Assertions
- **Lambdas**: Prefer lambda expressions over anonymous classes when appropriate
- **Typing**: Use Lombok annotations (@Data, @Builder) for reducing boilerplate
- **Nullability**: Consider using Optional for nullable return types
