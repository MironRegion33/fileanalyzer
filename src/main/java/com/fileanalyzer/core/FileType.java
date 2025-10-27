package com.fileanalyzer.core;

public enum FileType {
    JAVA(".java"),
    BASH(".sh"),
    UNKNOWN("");

    private final String extension;

    FileType(String extension) {
        this.extension = extension;
    }

    public String getExtension() {
        return extension;
    }

    public static FileType fromExtension(String extension) {
        for (FileType type : values()) {
            if (type.extension.equalsIgnoreCase(extension)) {
                return type;
            }
        }
        return UNKNOWN;
    }
}