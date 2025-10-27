package com.fileanalyzer.output;

import com.fileanalyzer.core.FileStats;
import java.util.Map;

public class PlainOutputFormatter implements OutputFormatter {

    @Override
    public String format(Map<String, FileStats> stats) {
        StringBuilder sb = new StringBuilder();
        sb.append("File Statistics by Extension:\n");
        sb.append("=" .repeat(80)).append("\n");

        if (stats.isEmpty()) {
            sb.append("No files found matching the criteria.\n");
            return sb.toString();
        }

        sb.append(String.format("%-10s %-10s %-15s %-15s %-15s %-15s%n",
                "Extension", "Files", "Size (bytes)", "Total Lines", "Non-empty", "Comments"));
        sb.append("-".repeat(80)).append("\n");

        for (Map.Entry<String, FileStats> entry : stats.entrySet()) {
            FileStats fileStats = entry.getValue();
            sb.append(String.format("%-10s %-10d %-15d %-15d %-15d %-15d%n",
                    entry.getKey(),
                    fileStats.getFileCount(),
                    fileStats.getTotalSize(),
                    fileStats.getTotalLines(),
                    fileStats.getNonEmptyLines(),
                    fileStats.getCommentLines()));
        }

        return sb.toString();
    }
}