package com.fileanalyzer.core;

import com.fileanalyzer.cli.CommandLineArgs;
import com.fileanalyzer.util.GitIgnoreParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FileProcessor {
    private final CommandLineArgs args;
    private final GitIgnoreParser gitIgnoreParser;
    private final FileAnalyzer fileAnalyzer;
    private final Map<String, FileStats> statsByExtension;
    private final ExecutorService executorService;

    public FileProcessor(CommandLineArgs args) throws IOException {
        this.args = args;
        this.gitIgnoreParser = args.isGitIgnore() ?
                new GitIgnoreParser(Path.of(args.getPath())) : null;
        this.fileAnalyzer = new FileAnalyzer();
        this.statsByExtension = new ConcurrentHashMap<>();
        this.executorService = Executors.newFixedThreadPool(args.getThreadCount());
    }

    public Map<String, FileStats> processFile(Path file) {
        if (!Files.isRegularFile(file)) {
            return statsByExtension;
        }

        String fileName = file.getFileName().toString();
        String extension = getExtension(fileName);

        if (!args.getIncludeExt().isEmpty() && !args.getIncludeExt().contains(extension)) {
            return statsByExtension;
        }

        if (args.getExcludeExt().contains(extension)) {
            return statsByExtension;
        }

        if (gitIgnoreParser != null && gitIgnoreParser.isIgnored(file)) {
            return statsByExtension;
        }

        executorService.submit(() -> {
            try {
                FileStats fileStats = fileAnalyzer.analyzeFile(file);
                statsByExtension.merge(extension, fileStats, (oldStats, newStats) -> {
                    oldStats.merge(newStats);
                    return oldStats;
                });
            } catch (IOException e) {
                System.err.println("Error analyzing file: " + file + " - " + e.getMessage());
            }
        });

        return statsByExtension;
    }

    public Map<String, FileStats> getStatsByExtension() {
        return statsByExtension;
    }

    public void shutdown() throws InterruptedException {
        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.HOURS);
    }

    private String getExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            return fileName.substring(dotIndex).toLowerCase();
        }
        return "";
    }
}