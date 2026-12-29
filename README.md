# Software DNA

### Multi-Language Software Architecture Reconstruction and Repository Intelligence

Software DNA is a full-stack static analysis and repository intelligence platform that reconstructs software architecture, extracts structural relationships, generates knowledge graphs, evaluates architectural health, and answers natural language questions about source code.

The platform combines static code analysis, graph-based reasoning, software engineering metrics, and natural language processing within an interactive web dashboard.

**Validated locally:** 187 automated Java tests passed · 11 successful API analysis requests · React production build passed.

## Key Features

### Multi-Language Static Analysis

- Java, Python, JavaScript and TypeScript parsing
- Automatic programming language detection
- Unified repository representation
- Extraction of classes, methods, fields and other software entities
- Cross-file relationship and dependency extraction

### Software Knowledge Graph

- Graph-based representation of software entities
- Class dependency and method-call graphs
- Inheritance and interface relationships
- Interactive graph visualization, filtering and zoom
- Focused subgraph retrieval
- Neo4j graph database integration at the engine level

### Architecture Reconstruction

- Automated architecture recovery
- Layered, MVC and microservices architecture classification
- Heuristic architecture candidate scoring
- Architectural layer identification
- Dependency violation and anomaly detection

### Software Metrics

- Lines of code (LOC)
- Cyclomatic complexity
- Method and field counts
- Fan-in and fan-out
- Coupling Between Objects (CBO)
- Depth of Inheritance Tree (DIT)
- Number of Children (NOC)
- Response for a Class (RFC)

### Architecture Health Analysis

- Architecture health scoring
- Structural quality assessment
- Dependency quality evaluation
- Layer compliance analysis
- Architectural anomaly detection
- Improvement recommendations

### Natural Language Repository Intelligence

The graph-grounded natural language query engine supports questions about class dependencies and dependents, method callers and callees, inheritance, impact analysis, reachability, software metrics and recovered architecture.

The core engine also includes Ollama-based answer generation using graph-derived context. The current web application exposes deterministic graph-grounded answers.

## Dashboard

The dashboard provides five views: Overview, Knowledge Graph, Architecture, Health & Quality, and Ask Software DNA. Users can analyze a local repository, explore its extracted structure and export the complete analysis as JSON.

### Repository Overview

![Repository Overview](docs/screenshots/overview_1.png)

![Repository Analysis](docs/screenshots/overview_2.png)

![Repository Metrics](docs/screenshots/overview_3.png)

### Interactive Knowledge Graph

![Knowledge Graph](docs/screenshots/knowledge-graph.png)

### Architecture Reconstruction

![Architecture Recovery](docs/screenshots/architecture_1.png)

![Architecture Analysis](docs/screenshots/architecture_2.png)

### Architecture Health and Quality

![Architecture Health](docs/screenshots/health.png)

### Natural Language Repository Intelligence

![Natural Language Queries](docs/screenshots/natural_language_query.png)

## System Architecture

```mermaid
flowchart TD
    A[Source Code Repository] --> B[Multi-Language Parser]
    B --> C[Unified Repository Model]

    C --> D[Software Metrics]
    C --> E[Knowledge Graph Builder]

    E --> F[Architecture Recovery]
    E --> G[Graph Query Engine]

    F --> H[Architecture Health Analysis]
    H --> I[Recommendations]

    G --> J[Natural Language Query Engine]

    D --> K[Java Application Layer]
    E --> K
    F --> K
    H --> K
    I --> K
    J --> K

    K --> L[Structured JSON]
    L --> M[FastAPI Backend]
    M --> N[React Dashboard]

    E -. Optional engine integration .-> O[Neo4j]
    J -. Optional engine integration .-> P[Ollama]
```

The React frontend sends analysis and query requests to FastAPI. The backend invokes the Java application through Maven, reads the structured JSON output, and returns it through the API. Architecture recovery in the current analysis path uses a repository-specific in-memory graph adapter.

## Technology Stack

| Component | Technologies |
|---|---|
| Static Analysis Engine | Java 21 |
| Java Parsing | JavaParser |
| Build System | Apache Maven |
| Backend | Python, FastAPI, Uvicorn |
| Frontend | React, Vite |
| Graph Visualization | React Flow |
| Graph Database | Neo4j (engine-level integration) |
| JSON Serialization | Jackson |
| LLM Integration | Ollama (engine-level integration) |
| Automated Testing | JUnit 5 |
| Version Control | Git and GitHub |

## Project Structure

```text
software-dna/
├── backend/             # FastAPI application and services
├── docs/                # Project documentation
│   └── screenshots/     # Dashboard screenshots
├── extractor/           # Extraction-related modules
├── frontend/            # React dashboard
├── parser-java/         # Core analysis engine
├── sample_projects/     # Sample repositories
├── tests/               # Project test resources
├── PROJECT_STATUS.md
└── README.md
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 21
- Apache Maven
- Python 3.14 (used in the verified local setup)
- Node.js 22 LTS or a compatible newer version
- npm
- Git

Neo4j and Ollama are optional for the current web application and are required only when using the corresponding engine integrations. Maven must be available on the system PATH.

### 1. Clone the Repository

```bash
git clone https://github.com/abhi24112006/software-dna.git
cd software-dna
```

### 2. Compile the Java Analysis Engine

```bash
cd parser-java
mvn clean compile
cd ..
```

### 3. Set Up the FastAPI Backend

In a PowerShell terminal from the project root:

```powershell
cd backend
python -m venv .venv
.\.venv\Scripts\Activate.ps1
pip install -r requirements.txt
python -m uvicorn app.main:app --host 127.0.0.1 --port 8000
```

- Backend: http://127.0.0.1:8000
- Interactive API documentation: http://127.0.0.1:8000/docs

Keep this terminal running.

### 4. Set Up the Frontend

Open a separate terminal from the project root.

```bash
cd frontend
npm ci
npm run dev
```

Open http://127.0.0.1:5173 in your browser.

The frontend uses a Vite proxy to communicate with the local FastAPI backend.

### 5. Analyze a Repository

Enter an absolute path to a repository accessible to the backend machine.

For example, if the project is cloned into `C:/software-dna`:

```text
C:/software-dna/sample_projects/java_test/architecture_test
```

Click **Analyze repository**. Explore the knowledge graph, recovered architecture, health metrics and natural language query interface.

## REST API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/` | API information |
| GET | `/health` | Health check |
| POST | `/analyze` | Complete repository analysis |
| POST | `/query` | Graph-grounded natural language query |

### Repository Analysis

```http
POST /analyze
```

Example request body:

```json
{
  "repository_path": "C:/software-dna/sample_projects/java_test/architecture_test"
}
```

The response includes repository metrics, detected languages, relationships, knowledge graph, architecture classification, architecture graph, architecture health and recommendations.

### Natural Language Query

```http
POST /query
```

Example request body:

```json
{
  "repository_path": "C:/software-dna/sample_projects/java_test/architecture_test",
  "question": "What does UserService depend on?"
}
```

Example answer from the verified test repository:

```text
UserService depends on UserRepository, User.
```

The response also includes the detected intent, resolved entity, graph-derived results and a focused subgraph when available.

### Example Query Formats

- What does UserService depend on?
- Who depends on UserService?
- What methods does UserController call?
- Who calls UserRepository.findById()?
- What is the impact of changing UserService?
- What is reachable from UserController?
- What are the metrics of UserController?
- What is the architecture of this repository?

The engine supports defined question patterns and resolves entities from the analyzed repository.

## Testing and Validation

### Java Regression Tests

| Metric | Result |
|---|---:|
| Total tests | 187 |
| Passed | 187 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

Run the test suite:

```bash
cd parser-java
mvn test
```

Some LLM integration tests require a running Ollama instance and the configured model.

### API Acceptance Tests

All 11 analysis requests completed successfully, covering 10 distinct sample repositories and a repeated repository analysis for isolation verification.

| Repository | Detected Architecture | Heuristic Score | Health | Anomalies |
|---|---|---:|---:|---:|
| Java architecture test | Layered | 90% | 97 | 0 |
| Java layered test | Layered | 90% | 97 | 0 |
| Java layered violation test | Layered | 80% | 71.5 | 1 |
| Java microservices test | Microservices | 100% | 100 | 0 |
| Java inheritance demo | Unknown | 0% | 30 | 0 |
| Java method dependency demo | Unknown | 0% | 30 | 0 |
| Java return dependency test | Unknown | 0% | 30 | 0 |
| Java general demo | Unknown | 0% | 30 | 0 |
| Python test | Layered | 90% | 97 | 0 |
| JavaScript test | Layered | 80% | 94 | 0 |

Classification scores are heuristic and are not measurements of classification accuracy. The lower health scores for unknown architecture reflect the scoring implementation and do not establish poor code quality by themselves.

### Repository Isolation

The architecture test repository was analyzed before and after nine other repositories. Both analyses returned identical results:

- 6 source files
- 30 knowledge graph nodes
- 38 knowledge graph edges
- Layered architecture with a heuristic score of 90%
- Architecture health score of 97

This supports repository isolation for the tested analysis sequence.

### Frontend Production Build

```bash
cd frontend
npm run build
```

The production build completed successfully, generating the distributable frontend in `dist/`.

## Current Limitations

- Architecture detection and health scoring are heuristic rather than statistically calibrated.
- An unknown architecture classification does not necessarily indicate poor software quality.
- JavaScript and TypeScript analysis may be less comprehensive than Java AST-based analysis.
- Dedicated TypeScript runtime acceptance testing remains pending.
- The current dashboard uses deterministic graph-grounded natural language answers.
- Ollama integration and architecture evolution tracking are available at the engine level but are not exposed through the current dashboard.
- Each API query reparses the selected repository.
- The current application is intended for local execution. Public deployment requires secure repository ingestion, access restrictions and appropriate resource limits.

## Applications

Software DNA can support:

- Understanding unfamiliar codebases
- Software architecture exploration
- Dependency analysis and change impact assessment
- Architectural quality inspection
- Software maintenance and modernization
- Repository-level documentation
- Graph-grounded codebase question answering

## Project Status

The core analysis engine, REST API and interactive frontend are implemented and locally operational.

The project has completed its core regression testing and multi-repository analysis acceptance tests, with release preparation underway.

---

Developed as an academic software engineering project focused on software architecture reconstruction, static analysis, software knowledge graphs and repository intelligence.
