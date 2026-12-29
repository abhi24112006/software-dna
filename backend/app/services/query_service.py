
import json
import shutil
import subprocess
import tempfile

from pathlib import Path


PROJECT_ROOT = Path(__file__).resolve().parents[3]
PARSER_DIR = PROJECT_ROOT / "parser-java"


class QueryService:

    def query(self, repository_path: str, question: str) -> dict:

        repository = Path(repository_path).expanduser().resolve()

        if not repository.is_dir():
            raise ValueError(
                f"Invalid repository path: {repository}"
            )

        if not question.strip():
            raise ValueError("Question cannot be blank.")

        if not PARSER_DIR.is_dir():
            raise RuntimeError("Java parser directory not found.")

        maven = shutil.which("mvn")

        if not maven:
            raise RuntimeError("Maven was not found in PATH.")

        with tempfile.TemporaryDirectory(
            prefix="softwaredna_query_"
        ) as temp_dir:

            temp_path = Path(temp_dir)

            output_path = temp_path / "query.json"

            question_path = temp_path / "question.txt"

            question_path.write_text(
                question,
                encoding="utf-8"
            )

            exec_args = (
                f'"{repository}" '
                f'"{output_path}" '
                f'"{question_path}"'
            )

            command = [
                maven,
                "exec:java",
                "-Dexec.mainClass="
                "com.softwaredna.application.RepositoryQueryApplication",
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

                raise RuntimeError("Repository query timed out.")

            if result.returncode != 0:

                raise RuntimeError(
                    "Java query failed:\n"
                    + result.stdout
                    + "\n"
                    + result.stderr
                )

            if not output_path.is_file():

                raise RuntimeError(
                    "Query JSON was not generated."
                )

            with output_path.open(
                "r", encoding="utf-8"
            ) as file:

                response = json.load(file)

            if response.get("status") == "error":

                raise ValueError(
                    response.get("message", "Query failed.")
                )

            return response
