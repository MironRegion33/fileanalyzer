package com.fileanalyzer.output;

public enum OutputFormat {
    PLAIN("plain", new PlainOutputFormatter()),
    JSON("json", new JsonOutputFormatter()),
    XML("xml", new XmlOutputFormatter());

    private final String name;
    private final OutputFormatter formatter;

    OutputFormat(String name, OutputFormatter formatter) {
        this.name = name;
        this.formatter = formatter;
    }

    public static OutputFormatter getFormatter(String formatName) {
        for (OutputFormat format : values()) {
            if (format.name.equalsIgnoreCase(formatName)) {
                return format.formatter;
            }
        }
        return PLAIN.formatter;
    }
}