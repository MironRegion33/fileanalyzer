package com.fileanalyzer.output;

import com.fileanalyzer.core.FileStats;

import java.util.Map;
import java.util.LinkedHashMap;

public class JsonOutputFormatter implements OutputFormatter {

    @Override
    public String format(Map<String, FileStats> stats) {
        Map<String, Object> result = new LinkedHashMap<>();

        for (Map.Entry<String, FileStats> entry : stats.entrySet()) {
            FileStats fileStats = entry.getValue();
            Map<String, Object> statMap = new LinkedHashMap<>();
            statMap.put("fileCount", fileStats.getFileCount());
            statMap.put("totalSize", fileStats.getTotalSize());
            statMap.put("totalLines", fileStats.getTotalLines());
            statMap.put("nonEmptyLines", fileStats.getNonEmptyLines());
            statMap.put("commentLines", fileStats.getCommentLines());

            result.put(entry.getKey(), statMap);
        }

        return toJsonString(result);
    }

    private String toJsonString(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");

        int i = 0;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb.append("  \"").append(entry.getKey()).append("\": ");

            if (entry.getValue() instanceof Map) {
                @SuppressWarnings("unchecked")
                Map<String, Object> innerMap = (Map<String, Object>) entry.getValue();
                sb.append(mapToJson(innerMap));
            } else {
                sb.append(entry.getValue());
            }

            if (++i < map.size()) {
                sb.append(",");
            }
            sb.append("\n");
        }

        sb.append("}");
        return sb.toString();
    }

    private String mapToJson(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");

        int i = 0;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb.append("    \"").append(entry.getKey()).append("\": ").append(entry.getValue());
            if (++i < map.size()) {
                sb.append(",");
            }
            sb.append("\n");
        }

        sb.append("  }");
        return sb.toString();
    }
}