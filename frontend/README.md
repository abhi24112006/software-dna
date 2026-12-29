# Software DNA frontend

React + Vite + React Flow dashboard for the existing Software DNA FastAPI/Java engine. No mock responses are included in the running app.

## Windows setup

Extract the ZIP into `C:\software-dna` so the frontend's package.json is at `C:\software-dna\frontend\package.json`.

Use Node.js 22 LTS (or a compatible newer version) and your existing backend virtual environment.

Terminal 1:

```powershell
cd C:\software-dna\backend
.\.venv\Scripts\Activate.ps1
python -m uvicorn app.main:app --host 127.0.0.1 --port 8000
```

Terminal 2:

```powershell
cd C:\software-dna\frontend
npm ci
npm run dev
```

Open http://127.0.0.1:5173. Click Analyze repository using the prefilled sample path, then explore the graph and test a supported NLP question.

The development and preview servers proxy `/api/*` to http://127.0.0.1:8000, stripping the /api prefix. No backend CORS changes are needed. Both processes must be running. The input is a directory visible to the backend machine, not a browser upload or Git URL. The backend requires compiled Java classes and Maven on PATH.

## Build

```powershell
npm run build
npm run preview
```

The production output is `dist/`. A public deployment requires an appropriate API reverse proxy and safer repository ingestion/authorization; do not expose the existing arbitrary-directory API publicly as is.

## Scope

- Overview and scalar repository metrics.
- Interactive graph with filtering, node selection, pan/zoom and labels.
- Architecture classification, heuristic candidate scores and evidence. The architecture diagram uses the recovered layer nodes and matching actual DEPENDS_ON edges from the knowledge graph.
- Health and recommendations.
- Graph-grounded deterministic Q&A with returned nodes, metrics and focused subgraph.
- Full analysis JSON export.

Queries reparse the active repository on the backend, as in the current API. The dashboard does not expose Ollama or historical evolution, because neither is wired to the current API contract. It does not change any server code. A new successful analysis clears the prior conversation.
