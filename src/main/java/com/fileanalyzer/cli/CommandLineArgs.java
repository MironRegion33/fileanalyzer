package com.fileanalyzer.cli;

import java.util.Set;
import java.util.HashSet;
import java.util.Collections;

public class CommandLineArgs {
    private String path;
    private boolean recursive = false;
    private int maxDepth = Integer.MAX_VALUE;
    private int threadCount = 1;
    private Set<String> includeExt = new HashSet<>();
    private Set<String> excludeExt = new HashSet<>();
    private boolean gitIgnore = false;
    private String outputFormat = "plain";
    private boolean help = false;

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public boolean isRecursive() {
        return recursive;
    }

    public void setRecursive(boolean recursive) {
        this.recursive = recursive;
    }

    public int getMaxDepth() {
        return maxDepth;
    }

    public void setMaxDepth(int maxDepth) {
        this.maxDepth = maxDepth;
    }

    public int getThreadCount() {
        return threadCount;
    }

    public void setThreadCount(int threadCount) {
        this.threadCount = threadCount;
    }

    public Set<String> getIncludeExt() {
        return Collections.unmodifiableSet(includeExt);
    }

    public void setIncludeExt(Set<String> includeExt) {
        this.includeExt = includeExt;
    }

    public Set<String> getExcludeExt() {
        return Collections.unmodifiableSet(excludeExt);
    }

    public void setExcludeExt(Set<String> excludeExt) {
        this.excludeExt = excludeExt;
    }

    public boolean isGitIgnore() {
        return gitIgnore;
    }

    public void setGitIgnore(boolean gitIgnore) {
        this.gitIgnore = gitIgnore;
    }

    public String getOutputFormat() {
        return outputFormat;
    }

    public void setOutputFormat(String outputFormat) {
        this.outputFormat = outputFormat;
    }

    public boolean isHelp() {
        return help;
    }

    public void setHelp(boolean help) {
        this.help = help;
    }
}