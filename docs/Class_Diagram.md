# Class Diagram — LearnTrack

This document contains the PlantUML source for the LearnTrack class diagram (`Class_Diagram.puml`) and instructions to render it.

Files:
- `docs/Class_Diagram.puml` — PlantUML source (classes, enums, repositories, services, utils, exceptions)
- `docs/Class_Diagram.md` — this README

Prerequisites:
- Java (for plantuml.jar) OR Homebrew on macOS
- Graphviz (required by PlantUML to render diagrams)

Install (macOS / zsh):
```bash
# Install graphviz and plantuml via Homebrew
brew install graphviz plantuml
```

Render commands:
```bash
# Render PNG (uses system plantuml)
plantuml -tpng docs/Class_Diagram.puml

# Or render SVG
plantuml -tsvg docs/Class_Diagram.puml

# Or using jar (if you downloaded plantuml.jar)
java -jar /path/to/plantuml.jar -tpng docs/Class_Diagram.puml
```

Output:
- `docs/Class_Diagram.png` (or `.svg`) will be generated in the same directory.

Notes:
- The diagram models composition (repositories -> entity lists), inheritance (Student -> Person), enum usage, and service/repository/util dependencies.

