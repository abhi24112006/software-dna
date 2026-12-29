
from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field

from app.services.analysis_service import AnalysisService


app = FastAPI(
    title="Software DNA API",
    description="Software Architecture Reconstruction and Analysis",
    version="1.0.0"
)


analysis_service = AnalysisService()


class AnalysisRequest(BaseModel):

    repository_path: str = Field(min_length=1)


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
