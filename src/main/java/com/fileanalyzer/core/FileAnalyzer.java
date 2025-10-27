package com.fileanalyzer.core;

import com.fileanalyzer.util.LineAnalyzer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileAnalyzer {

    public FileStats analyzeFile(Path filePath) throws IOException {
        FileStats stats = new FileStats();
        FileType fileType = FileType.fromExtension(getExtension(filePath));

        long size = Files.size(filePath);
        List<String> lines = Files.readAllLines(filePath);

        long totalLines = lines.size();
        long nonEmptyLines = 0;
        long commentLines = 0;

        for (String line : lines) {
            String trimmedLine = line.trim();

            if (!trimmedLine.isEmpty()) {
                nonEmptyLines++;
            }

            if (LineAnalyzer.isCommentLine(trimmedLine, fileType)) {
                commentLines++;
            }
        }

        stats.addFile(size, totalLines, nonEmptyLines, commentLines);
        return stats;
    }

    private String getExtension(Path filePath) {
        String fileName = filePath.getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            return fileName.substring(dotIndex).toLowerCase();
        }
        return "";
    }
}