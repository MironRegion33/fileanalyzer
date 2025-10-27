package com.fileanalyzer.util;

import com.fileanalyzer.core.FileType;

public class LineAnalyzer {

    public static boolean isCommentLine(String line, FileType fileType) {
        if (line.isEmpty()) {
            return false;
        }

        switch (fileType) {
            case JAVA:
                return line.startsWith("//") || line.startsWith("/*") || line.startsWith("*");
            case BASH:
                return line.startsWith("#");
            default:
                return false;
        }
    }

    public static boolean isNonEmptyLine(String line) {
        return !line.trim().isEmpty();
    }
}