

\# Software DNA Backend



FastAPI-based REST API connecting the Software DNA frontend to the Java static analysis and repository intelligence engine.



\## Setup



1\. Compile the Java engine using `mvn clean compile` inside `parser-java`.

2\. Create and activate a Python virtual environment.

3\. Install dependencies using `pip install -r requirements.txt`.

4\. Start the API:



```bash

python -m uvicorn app.main:app --host 127.0.0.1 --port 8000

```



\## Endpoints



| Method | Endpoint | Description |

|---|---|---|

| GET | `/` | API information |

| GET | `/health` | Health check |

| POST | `/analyze` | Complete repository analysis |

| POST | `/query` | Graph-grounded natural language query |



Swagger documentation is available at:



http://127.0.0.1:8000/docs



The repository path supplied to the API must refer to a directory accessible to the backend machine.



For full installation instructions, system architecture, testing results and project information, refer to the root README.



\## Deployment Note



The current API is intended for local execution. Arbitrary filesystem access must be restricted before public deployment.



