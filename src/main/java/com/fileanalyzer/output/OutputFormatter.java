package com.fileanalyzer.output;

import com.fileanalyzer.core.FileStats;
import java.util.Map;

public interface OutputFormatter {
    String format(Map<String, FileStats> stats);
}