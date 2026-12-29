
from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field

from app.services.analysis_service import AnalysisService
from app.services.query_service import QueryService


app = FastAPI(
    title="Software DNA API",
    description="Software Architecture Reconstruction and Analysis",
    version="1.0.0"
)


analysis_service = AnalysisService()
query_service = QueryService()


class AnalysisRequest(BaseModel):

    repository_path: str = Field(min_length=1)


class QueryRequest(BaseModel):

    repository_path: str = Field(min_length=1)
    question: str = Field(min_length=1, max_length=2000)


@app.get("/")
def root():

    return {
        "status": "running",
        "project": "Software DNA",
        "version": "1.0.0",
        "message": "Software DNA API is operational"
    }


@app.get("/health")
def health():

    return {
        "status": "healthy"
    }


@app.post("/analyze")
def analyze_repository(request: AnalysisRequest):

    try:

        return analysis_service.analyze(
            request.repository_path
        )

    except ValueError as error:

        raise HTTPException(
            status_code=400,
            detail=str(error)
        )

    except Exception as error:

        raise HTTPException(
            status_code=500,
            detail=str(error)
        )


@app.post("/query")
def query_repository(request: QueryRequest):

    try:

        return query_service.query(
            request.repository_path,
            request.question
        )

    except ValueError as error:

        raise HTTPException(
            status_code=400,
            detail=str(error)
        )

    except Exception as error:

        raise HTTPException(
            status_code=500,
            detail=str(error)
        )
