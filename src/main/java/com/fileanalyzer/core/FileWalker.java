package com.fileanalyzer.core;

import com.fileanalyzer.cli.CommandLineArgs;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.EnumSet;
import java.util.Map;
import java.nio.file.Files;

public class FileWalker {
    private final CommandLineArgs args;

    public FileWalker(CommandLineArgs args) {
        this.args = args;
    }

    public Map<String, FileStats> walk() throws IOException, InterruptedException {
        Path startPath = Paths.get(args.getPath());

        if (!Files.exists(startPath) || !Files.isDirectory(startPath)) {
            throw new IllegalArgumentException("Path does not exist or is not a directory: " + args.getPath());
        }

        FileProcessor processor = new FileProcessor(args);

        if (args.isRecursive()) {
            Files.walkFileTree(startPath,
                    EnumSet.noneOf(FileVisitOption.class),
                    args.getMaxDepth(),
                    new SimpleFileVisitor<Path>() {
                        @Override
                        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                            processor.processFile(file);
                            return FileVisitResult.CONTINUE;
                        }

                        @Override
                        public FileVisitResult visitFileFailed(Path file, IOException exc) {
                            System.err.println("Cannot access file: " + file + " - " + exc.getMessage());
                            return FileVisitResult.CONTINUE;
                        }
                    });
        } else {
            Files.list(startPath)
                    .filter(Files::isRegularFile)
                    .forEach(processor::processFile);
        }

        processor.shutdown();
        return processor.getStatsByExtension();
    }
}