
package com.softwaredna.application;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

import com.softwaredna.analysis.architecture.ArchitectureAnalyzer;
import com.softwaredna.analysis.architecture.ArchitectureGraph;
import com.softwaredna.analysis.architecture.ArchitectureGraphAnalyzer;
import com.softwaredna.analysis.architecture.ArchitectureHealthAnalyzer;
import com.softwaredna.analysis.architecture.ArchitectureHealthReport;
import com.softwaredna.analysis.architecture.ArchitectureRecommendationAnalyzer;
import com.softwaredna.analysis.architecture.ArchitectureReport;
import com.softwaredna.graph.ArchitectureGraphRepository;
import com.softwaredna.knowledge.KnowledgeGraph;
import com.softwaredna.knowledge.KnowledgeGraphBuilder;
import com.softwaredna.model.RepositoryModel;
import com.softwaredna.parser.MultiLanguageRepositoryParser;

public class SoftwareDNAApplication {

    public static void main(String[] args) throws IOException {

        // 1. Validate repository path

        if (args.length == 0) {
            throw new IllegalArgumentException(
                    "Please provide a repository path."
            );
        }

        Path repositoryPath = Path.of(args[0])
                .toAbsolutePath()
                .normalize();

        if (!Files.isDirectory(repositoryPath)) {
            throw new IllegalArgumentException(
                    "Invalid repository path: " + repositoryPath
            );
        }

        Path outputPath = args.length >= 2
                ? Path.of(args[1])
                : Path.of("output", "analysis.json");

        System.out.println(
                "Analyzing repository: " + repositoryPath
        );

        // 2. Parse repository

        MultiLanguageRepositoryParser parser =
                new MultiLanguageRepositoryParser();

        RepositoryModel repository =
                parser.parseRepository(
                        repositoryPath.toString()
                );

        // 3. Build knowledge graph

        KnowledgeGraphBuilder graphBuilder =
                new KnowledgeGraphBuilder();

        KnowledgeGraph graph =
                graphBuilder.build(repository);

        // 4. Create repository-isolated graph adapter

        ArchitectureGraphRepository graphRepository =
                new ArchitectureGraphRepository(graph);

        // 5. Architecture recovery

        ArchitectureAnalyzer architectureAnalyzer =
                new ArchitectureAnalyzer(graphRepository);

        ArchitectureReport architectureReport =
                architectureAnalyzer.analyze(
                        graphRepository.getClassNodes()
                );

        // 6. Architecture dependency graph

        ArchitectureGraphAnalyzer architectureGraphAnalyzer =
                new ArchitectureGraphAnalyzer(graphRepository);

        ArchitectureGraph architectureGraph =
                architectureGraphAnalyzer.build(
                        architectureReport
                );

        // 7. Architecture health analysis

        ArchitectureHealthAnalyzer healthAnalyzer =
                new ArchitectureHealthAnalyzer();

        ArchitectureHealthReport healthReport =
                healthAnalyzer.analyze(architectureReport);

        // 8. Architecture recommendations

        ArchitectureRecommendationAnalyzer recommendationAnalyzer =
                new ArchitectureRecommendationAnalyzer();

        // 9. Construct structured JSON result

        Map<String, Object> result =
                new LinkedHashMap<>();

        result.put("schemaVersion", "1.0");

        result.put("status", "success");

        result.put(
                "repository",
                repository.getRepositoryName()
        );

        result.put(
                "filesParsed",
                repository.getFiles().size()
        );

        result.put(
                "languages",
                parser.detectLanguages(repositoryPath.toString())
        );

        result.put(
                "metrics",
                repository.getMetrics()
        );

        result.put(
                "relationships",
                repository.getRelationships()
        );

        result.put(
                "knowledgeGraph",
                graph
        );

        result.put(
                "architecture",
                architectureReport
        );

        result.put(
                "architectureGraph",
                architectureGraph
        );

        result.put(
                "architectureHealth",
                healthReport
        );

        result.put(
                "recommendations",
                recommendationAnalyzer.analyze(architectureReport)
        );

        // 10. Export JSON

        AnalysisJsonExporter exporter =
                new AnalysisJsonExporter();

        exporter.export(result, outputPath);

        // 11. Completion summary

        System.out.println();
        System.out.println("Repository analysis completed.");

        System.out.println(
                "Files parsed: " + repository.getFiles().size()
        );

        System.out.println(
                "JSON exported to: "
                + outputPath.toAbsolutePath()
        );
    }
}
