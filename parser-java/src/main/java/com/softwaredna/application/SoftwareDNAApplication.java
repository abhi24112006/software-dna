package com.softwaredna.application;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.softwaredna.model.RepositoryModel;
import com.softwaredna.parser.MultiLanguageRepositoryParser;

public class SoftwareDNAApplication {

    public static void main(String[] args) throws IOException {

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

        System.out.println("Analyzing repository: "
                + repositoryPath);

        MultiLanguageRepositoryParser parser =
                new MultiLanguageRepositoryParser();

        parser.detectLanguages(repositoryPath.toString())
                .print();

        RepositoryModel repository =
                parser.parseRepository(
                        repositoryPath.toString()
                );

        System.out.println("Repository analysis completed.");
        System.out.println("Files parsed: "
                + repository.getFiles().size());
    }
}