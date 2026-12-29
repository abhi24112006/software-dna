
import json
import shutil
import subprocess
import tempfile

from pathlib import Path


PROJECT_ROOT = Path(__file__).resolve().parents[3]
PARSER_DIR = PROJECT_ROOT / "parser-java"


class AnalysisService:

    def analyze(self, repository_path: str) -> dict:

        repository = Path(repository_path).expanduser().resolve()

        if not repository.is_dir():
            raise ValueError(
                f"Invalid repository path: {repository}"
            )

        if not PARSER_DIR.is_dir():
            raise RuntimeError(
                f"Parser directory not found: {PARSER_DIR}"
            )

        maven = shutil.which("mvn")

        if not maven:
            raise RuntimeError("Maven was not found in PATH.")

        with tempfile.TemporaryDirectory(
            prefix="softwaredna_"
        ) as temp_dir:

            output_path = Path(temp_dir) / "analysis.json"

            exec_args = f'"{repository}" "{output_path}"'

            command = [
                maven,
                "exec:java",
                "-Dexec.mainClass="
                "com.softwaredna.application.SoftwareDNAApplication",
                f"-Dexec.args={exec_args}"
            ]

            try:
                result = subprocess.run(
                    command,
                    cwd=PARSER_DIR,
                    capture_output=True,
                    text=True,
                    encoding="utf-8",
                    errors="replace",
                    timeout=120
                )

            except subprocess.TimeoutExpired:
                raise RuntimeError(
                    "Repository analysis timed out."
                )

            if result.returncode != 0:
                raise RuntimeError(
                    "Java analysis failed:\n"
                    + result.stdout
                    + "\n"
                    + result.stderr
                )

            if not output_path.is_file():
                raise RuntimeError(
                    "Analysis JSON was not generated."
                )

            with output_path.open("r", encoding="utf-8") as file:
                return json.load(file)
