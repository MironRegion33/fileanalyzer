package com.fileanalyzer.output;

import com.fileanalyzer.core.FileStats;
import java.util.Map;

public class XmlOutputFormatter implements OutputFormatter {

    @Override
    public String format(Map<String, FileStats> stats) {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<fileStatistics>\n");

        for (Map.Entry<String, FileStats> entry : stats.entrySet()) {
            FileStats fileStats = entry.getValue();
            sb.append("  <extension name=\"").append(escapeXml(entry.getKey())).append("\">\n");
            sb.append("    <fileCount>").append(fileStats.getFileCount()).append("</fileCount>\n");
            sb.append("    <totalSize>").append(fileStats.getTotalSize()).append("</totalSize>\n");
            sb.append("    <totalLines>").append(fileStats.getTotalLines()).append("</totalLines>\n");
            sb.append("    <nonEmptyLines>").append(fileStats.getNonEmptyLines()).append("</nonEmptyLines>\n");
            sb.append("    <commentLines>").append(fileStats.getCommentLines()).append("</commentLines>\n");
            sb.append("  </extension>\n");
        }

        sb.append("</fileStatistics>");
        return sb.toString();
    }

    private String escapeXml(String text) {
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}