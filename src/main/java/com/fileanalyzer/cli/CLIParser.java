package com.fileanalyzer.cli;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;

import java.util.Set;
import java.util.HashSet;

public class CLIParser {

    public static CommandLineArgs parse(String[] args) throws ParseException {
        Options options = createOptions();
        CommandLineParser parser = new DefaultParser();
        CommandLine cmd = parser.parse(options, args);

        CommandLineArgs cliArgs = new CommandLineArgs();

        if (cmd.hasOption("help")) {
            cliArgs.setHelp(true);
            return cliArgs;
        }

        if (!cmd.hasOption("path")) {
            throw new ParseException("Path parameter is required");
        }

        cliArgs.setPath(cmd.getOptionValue("path"));
        cliArgs.setRecursive(cmd.hasOption("recursive"));

        if (cmd.hasOption("max-depth")) {
            cliArgs.setMaxDepth(Integer.parseInt(cmd.getOptionValue("max-depth")));
        }

        if (cmd.hasOption("thread")) {
            cliArgs.setThreadCount(Integer.parseInt(cmd.getOptionValue("thread")));
        }

        if (cmd.hasOption("include-ext")) {
            cliArgs.setIncludeExt(parseExtensions(cmd.getOptionValue("include-ext")));
        }

        if (cmd.hasOption("exclude-ext")) {
            cliArgs.setExcludeExt(parseExtensions(cmd.getOptionValue("exclude-ext")));
        }

        cliArgs.setGitIgnore(cmd.hasOption("git-ignore"));

        if (cmd.hasOption("output")) {
            cliArgs.setOutputFormat(cmd.getOptionValue("output"));
        }

        return cliArgs;
    }

    private static Options createOptions() {
        Options options = new Options();

        options.addOption(Option.builder()
                .longOpt("path")
                .hasArg()
                .argName("path")
                .desc("Path to directory for statistics collection")
                .build());

        options.addOption(Option.builder()
                .longOpt("recursive")
                .desc("Perform recursive traversal")
                .build());

        options.addOption(Option.builder()
                .longOpt("max-depth")
                .hasArg()
                .argName("number")
                .desc("Maximum recursion depth")
                .build());

        options.addOption(Option.builder()
                .longOpt("thread")
                .hasArg()
                .argName("number")
                .desc("Number of threads to use")
                .build());

        options.addOption(Option.builder()
                .longOpt("include-ext")
                .hasArg()
                .argName("ext1,ext2,ext3,...")
                .desc("Process only files with specified extensions")
                .build());

        options.addOption(Option.builder()
                .longOpt("exclude-ext")
                .hasArg()
                .argName("ext1,ext2,ext3,...")
                .desc("Exclude files with specified extensions")
                .build());

        options.addOption(Option.builder()
                .longOpt("git-ignore")
                .desc("Ignore files specified in .gitignore")
                .build());

        options.addOption(Option.builder()
                .longOpt("output")
                .hasArg()
                .argName("plain|xml|json")
                .desc("Output format")
                .build());

        options.addOption(Option.builder()
                .longOpt("help")
                .desc("Show help")
                .build());

        return options;
    }

    private static Set<String> parseExtensions(String extString) {
        Set<String> extensions = new HashSet<>();
        if (extString != null && !extString.trim().isEmpty()) {
            String[] parts = extString.split(",");
            for (String part : parts) {
                String ext = part.trim().toLowerCase();
                if (!ext.isEmpty()) {
                    if (!ext.startsWith(".")) {
                        ext = "." + ext;
                    }
                    extensions.add(ext);
                }
            }
        }
        return extensions;
    }

    public static void printHelp() {
        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp("file-stats-analyzer", createOptions());
    }
}