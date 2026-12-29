

\# Software DNA



\### Multi-Language Software Architecture Reconstruction and Repository Intelligence



Software DNA is a full-stack static analysis and repository intelligence platform that reconstructs software architecture, extracts structural relationships, generates knowledge graphs, evaluates architectural health, and answers natural language questions about source code.



The platform combines static code analysis, graph-based reasoning, software engineering metrics, and natural language processing within an interactive web dashboard.



\## Key Features



\### Multi-Language Static Analysis



\- Java, Python, JavaScript and TypeScript parsing

\- Automatic programming language detection

\- Unified repository representation

\- Extraction of classes, methods, fields and other software entities

\- Cross-file relationship and dependency extraction



\### Software Knowledge Graph



\- Graph-based representation of software entities

\- Class dependency graphs

\- Method-call relationships

\- Inheritance and interface relationships

\- Interactive graph visualization and filtering

\- Focused subgraph retrieval

\- Neo4j graph database integration at the engine level



\### Architecture Reconstruction



\- Automated architecture recovery

\- Layered architecture detection

\- MVC architecture detection

\- Microservices architecture detection

\- Architecture candidate scoring

\- Architectural layer identification

\- Dependency violation and anomaly detection



\### Software Metrics



Extraction and aggregation of software engineering metrics, including:



\- Lines of code (LOC)

\- Cyclomatic complexity

\- Method and field counts

\- Fan-in and fan-out

\- Coupling Between Objects (CBO)

\- Depth of Inheritance Tree (DIT)

\- Number of Children (NOC)

\- Response for a Class (RFC)



\### Architecture Health Analysis



\- Architecture health scoring

\- Structural quality assessment

\- Dependency quality evaluation

\- Layer compliance analysis

\- Architectural anomaly detection

\- Improvement recommendations



\### Natural Language Repository Intelligence



A graph-grounded natural language query engine supporting questions about:



\- Class dependencies and dependents

\- Method callers and callees

\- Inheritance relationships

\- Impact analysis

\- Graph reachability

\- Software metrics

\- Recovered architecture



The core engine also includes Ollama-based answer generation using graph-derived context. The current web application exposes deterministic graph-grounded answers.



\## System Architecture



```mermaid

flowchart TD

&#x20;   A\[Source Code Repository] --> B\[Multi-Language Parser]

&#x20;   B --> C\[Unified Repository Model]



&#x20;   C --> D\[Software Metrics]

&#x20;   C --> E\[Knowledge Graph Builder]



&#x20;   E --> F\[Architecture Recovery]

&#x20;   E --> G\[Graph Query Engine]



&#x20;   F --> H\[Architecture Health Analysis]

&#x20;   H --> I\[Recommendations]



&#x20;   G --> J\[Natural Language Query Engine]



&#x20;   D --> K\[Java Application Layer]

&#x20;   E --> K

&#x20;   F --> K

&#x20;   H --> K

&#x20;   I --> K

&#x20;   J --> K



&#x20;   K --> L\[Structured JSON]

&#x20;   L --> M\[FastAPI Backend]

&#x20;   M --> N\[React Dashboard]



&#x20;   E -. Optional engine integration .-> O\[Neo4j]

&#x20;   J -. Optional engine integration .-> P\[Ollama]

```



\## Technology Stack



| Component | Technologies |

|---|---|

| Static Analysis Engine | Java 21 |

| Java Parsing | JavaParser |

| Build System | Apache Maven |

| Backend | Python, FastAPI, Uvicorn |

| Frontend | React, Vite |

| Graph Visualization | React Flow |

| Graph Database | Neo4j |

| JSON Serialization | Jackson |

| LLM Integration | Ollama |

| Automated Testing | JUnit 5 |

| Version Control | Git and GitHub |



\## Project Structure



```text

software-dna/

├── backend/             # FastAPI application

├── docs/                # Project documentation

├── extractor/           # Extraction-related modules

├── frontend/            # React dashboard

├── parser-java/         # Core analysis engine

├── sample\_projects/     # Sample repositories

├── tests/               # Project test resources

├── PROJECT\_STATUS.md

└── README.md

```



\## Getting Started



\### Prerequisites



\- Java Development Kit (JDK) 21

\- Apache Maven

\- Python 3.14 (used in the verified local setup)

\- Node.js 22 LTS or a compatible newer version

\- npm

\- Git



Neo4j and Ollama are optional for the current web application and are required only when using the corresponding engine integrations.



\### 1. Clone the Repository



```bash

git clone https://github.com/abhi24112006/software-dna.git

cd software-dna

```



\### 2. Compile the Java Analysis Engine



```bash

cd parser-java

mvn clean compile

cd ..

```



\### 3. Set Up the FastAPI Backend



```powershell

cd backend



python -m venv .venv



.\\.venv\\Scripts\\Activate.ps1



pip install -r requirements.txt



python -m uvicorn app.main:app --host 127.0.0.1 --port 8000

```



The backend is available at:



```text

http://127.0.0.1:8000

```



Interactive API documentation:



```text

http://127.0.0.1:8000/docs

```



Keep the backend running.



\### 4. Set Up the Frontend



Open a separate terminal from the project root.



```bash

cd frontend

npm ci

npm run dev

```



Open the dashboard:



```text

http://127.0.0.1:5173

```



The frontend uses a Vite proxy to communicate with the local FastAPI backend.



\### 5. Analyze a Repository



Enter an absolute path to a repository accessible to the backend machine.



For example, on Windows:



```text

C:/software-dna/sample\_projects/java\_test/architecture\_test

```



Click \*\*Analyze repository\*\* to generate the repository analysis.



\## Dashboard



The Software DNA dashboard provides five main views:



1\. \*\*Overview\*\* — Repository statistics, architecture classification and health summary.

2\. \*\*Knowledge Graph\*\* — Interactive software entity and relationship visualization.

3\. \*\*Architecture\*\* — Recovered architectural layers, dependency relationships and supporting evidence.

4\. \*\*Health \& Quality\*\* — Architecture health scores, violations and recommendations.

5\. \*\*Ask Software DNA\*\* — Graph-grounded natural language queries and focused subgraph visualization.



The dashboard also supports exporting the complete analysis as a JSON file.



\## REST API



\### Health Check



```http

GET /health

```



\### Repository Analysis



```http

POST /analyze

```



Example request:



```json

{

&#x20; "repository\_path": "C:/software-dna/sample\_projects/java\_test/architecture\_test"

}

```



The response includes repository metrics, detected languages, relationships, knowledge graph, architecture classification, architecture health and recommendations.



\### Natural Language Query



```http

POST /query

```



Example request:



```json

{

&#x20; "repository\_path": "C:/software-dna/sample\_projects/java\_test/architecture\_test",

&#x20; "question": "What does UserService depend on?"

}

```



Example answer:



```text

UserService depends on UserRepository, User.

```



The response also includes the detected intent, resolved entity, graph-derived results and a focused subgraph when available.



\## Example Query Formats



\- What does UserService depend on?

\- Who depends on UserService?

\- What methods does UserController call?

\- Who calls UserRepository.findById()?

\- What is the impact of changing UserService?

\- What is reachable from UserController?

\- What are the metrics of UserController?

\- What is the architecture of this repository?



\## Testing and Validation



The project underwent automated regression testing and multi-repository API acceptance testing.



\### Java Regression Tests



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



\### API Acceptance Tests



All 11 analysis requests completed successfully, covering 10 distinct sample repositories and a repeated repository analysis for isolation verification.



| Repository | Detected Architecture | Health | Anomalies |

|---|---|---:|---:|

| Java architecture test | Layered | 97 | 0 |

| Java layered test | Layered | 97 | 0 |

| Java layered violation test | Layered | 71.5 | 1 |

| Java microservices test | Microservices | 100 | 0 |

| Python test | Layered | 97 | 0 |

| JavaScript test | Layered | 94 | 0 |



Additional Java repositories were tested for inheritance, method dependencies, return-type dependencies and general parsing.



\### Repository Isolation



The architecture test repository was analyzed before and after nine other repositories.



Both analyses returned identical results:



\- 6 source files

\- 30 knowledge graph nodes

\- 38 knowledge graph edges

\- Layered architecture with a heuristic score of 90%

\- Architecture health score of 97



This validates repository isolation for the tested analysis sequence.



\### Frontend Production Build



```bash

cd frontend

npm run build

```



The production build completed successfully, generating an optimized frontend distribution.



\## Current Limitations



\- Architecture detection and health scoring are heuristic rather than statistically calibrated.

\- An unknown architecture classification does not necessarily indicate poor software quality.

\- JavaScript and TypeScript analysis may be less comprehensive than Java AST-based analysis.

\- Dedicated TypeScript runtime acceptance testing remains pending.

\- The current dashboard uses deterministic graph-grounded natural language answers.

\- Ollama integration and architecture evolution tracking are available at the engine level but are not exposed through the current dashboard.

\- Each API query reparses the selected repository.

\- The current application is intended for local execution. Public deployment requires secure repository ingestion, access restrictions and appropriate resource limits.



\## Applications



Software DNA can support:



\- Understanding unfamiliar codebases

\- Software architecture exploration

\- Dependency analysis

\- Change impact assessment

\- Architectural quality inspection

\- Software maintenance and modernization

\- Repository-level documentation

\- Graph-grounded codebase question answering



\## Project Status



The core analysis engine, REST API and interactive frontend are implemented and locally operational.



The project has completed its core regression testing and multi-repository analysis acceptance tests, with release preparation underway.



\---



Developed as an academic software engineering project focused on software architecture reconstruction, static analysis, software knowledge graphs and repository intelligence.



