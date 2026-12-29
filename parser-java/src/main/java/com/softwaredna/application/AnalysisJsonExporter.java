
package com.softwaredna.application;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public class AnalysisJsonExporter {

    private final ObjectMapper mapper;

    public AnalysisJsonExporter() {

        mapper = new ObjectMapper();

        mapper.enable(
                SerializationFeature.INDENT_OUTPUT
        );
    }

    public void export(
            Map<String, Object> result,
            Path outputPath
    ) throws IOException {

        Path absolutePath = outputPath
                .toAbsolutePath()
                .normalize();

        Files.createDirectories(
                absolutePath.getParent()
        );

        mapper.writeValue(
                absolutePath.toFile(),
                result
        );
    }
}
