package com.fileanalyzer.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class GitIgnoreParser {
    private final List<Pattern> patterns;
    private final Path basePath;

    public GitIgnoreParser(Path basePath) throws IOException {
        this.basePath = basePath;
        this.patterns = new ArrayList<>();
        loadGitIgnore();
    }

    private void loadGitIgnore() throws IOException {
        Path gitIgnorePath = basePath.resolve(".gitignore");
        if (Files.exists(gitIgnorePath)) {
            List<String> lines = Files.readAllLines(gitIgnorePath);
            for (String line : lines) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    String pattern = convertToRegex(line);
                    patterns.add(Pattern.compile(pattern));
                }
            }
        }
    }

    public boolean isIgnored(Path file) {
        Path relativePath = basePath.relativize(file);
        String pathString = relativePath.toString().replace("\\", "/");

        for (Pattern pattern : patterns) {
            if (pattern.matcher(pathString).matches()) {
                return true;
            }
        }

        return false;
    }

    private String convertToRegex(String gitIgnorePattern) {
        String regex = gitIgnorePattern;

        regex = regex.replaceAll("([\\\\\\.\\[\\]\\{\\}\\(\\)\\+\\|\\^\\$])", "\\\\$1");

        regex = regex.replace("*", ".*");

        regex = regex.replace("?", ".");

        if (regex.startsWith("/")) {
            regex = "^" + regex.substring(1);
        } else {
            regex = "^(.*/)?" + regex;
        }

        if (regex.endsWith("/")) {
            regex = regex.substring(0, regex.length() - 1) + "(/.*)?";
        }

        return regex + "$";
    }
}