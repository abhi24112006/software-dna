
package com.softwaredna.application;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

import com.softwaredna.analysis.architecture.ArchitectureReport;
import com.softwaredna.graph.ArchitectureGraphRepository;
import com.softwaredna.knowledge.KnowledgeGraph;
import com.softwaredna.knowledge.KnowledgeGraphBuilder;
import com.softwaredna.model.RepositoryModel;
import com.softwaredna.parser.MultiLanguageRepositoryParser;
import com.softwaredna.parser.nlp.NaturalLanguageQueryEngine;
import com.softwaredna.parser.nlp.QueryIntent;
import com.softwaredna.parser.nlp.QueryIntentDetector;
import com.softwaredna.parser.nlp.QueryResult;

public class RepositoryQueryApplication {

    public static void main(String[] args) throws IOException {

        if (args.length < 3) {
            throw new IllegalArgumentException(
                    "Required arguments: repository path, output path, question file"
            );
        }

        Path repositoryPath = Path.of(args[0])
                .toAbsolutePath()
                .normalize();

        Path outputPath = Path.of(args[1]);

        String question = Files.readString(
                Path.of(args[2])
        ).trim();

        if (!Files.isDirectory(repositoryPath)) {
            throw new IllegalArgumentException(
                    "Invalid repository path: " + repositoryPath
            );
        }

        if (question.isBlank()) {
            throw new IllegalArgumentException(
                    "Question cannot be blank."
            );
        }

        // Parse repository

        MultiLanguageRepositoryParser parser =
                new MultiLanguageRepositoryParser();

        RepositoryModel repository =
                parser.parseRepository(repositoryPath.toString());

        // Build knowledge graph

        KnowledgeGraphBuilder builder =
                new KnowledgeGraphBuilder();

        KnowledgeGraph graph = builder.build(repository);

        // Repository-isolated architecture adapter

        ArchitectureGraphRepository graphRepository =
                new ArchitectureGraphRepository(graph);

        // Initialize existing NLP engine

        NaturalLanguageQueryEngine engine =
                new NaturalLanguageQueryEngine(
                        graph,
                        graphRepository,
                        null,
                        repository
                );

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("schemaVersion", "1.0");
        result.put("repository", repository.getRepositoryName());
        result.put("question", question);

        try {

            QueryIntentDetector detector =
                    new QueryIntentDetector();

            QueryIntent intent = detector.detectIntent(question);

            result.put("intent", intent);

            if (intent == QueryIntent.ARCHITECTURE) {

                ArchitectureReport report =
                        engine.askArchitecture(question);

                result.put("status", "success");

                result.put(
                        "answer",
                        "The detected architecture is "
                        + report.getArchitectureStyle()
                        + " with confidence "
                        + Math.round(report.getConfidence() * 100)
                        + "%."
                );

                result.put("architecture", report);

            } else {

                QueryResult queryResult = engine.ask(question);

                String answer = engine.askAndAnswer(question);

                result.put("status", "success");
                result.put("answer", answer);
                result.put("entity", queryResult.getEntity());
                result.put("nodes", queryResult.getNodes());
                result.put("metrics", queryResult.getMetrics());
                result.put("subgraph", queryResult.getSubgraph());
                result.put("resultCount", queryResult.getResultCount());
            }

        } catch (IllegalArgumentException |
                 UnsupportedOperationException exception) {

            result.put("status", "error");
            result.put("message", exception.getMessage());
        }

        // Export structured query response

        AnalysisJsonExporter exporter =
                new AnalysisJsonExporter();

        exporter.export(result, outputPath);

        System.out.println("Query completed.");

        System.out.println(
                "JSON exported to: " + outputPath.toAbsolutePath()
        );
    }
}
