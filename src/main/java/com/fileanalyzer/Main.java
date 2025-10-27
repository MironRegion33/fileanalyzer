package com.fileanalyzer;

import com.fileanalyzer.cli.CommandLineArgs;
import com.fileanalyzer.cli.CLIParser;
import com.fileanalyzer.core.FileWalker;
import com.fileanalyzer.output.OutputFormatter;
import com.fileanalyzer.output.OutputFormat;

public class Main {
    public static void main(String[] args) {
        try {
            CommandLineArgs cliArgs = CLIParser.parse(args);

            if (cliArgs.isHelp()) {
                CLIParser.printHelp();
                return;
            }

            FileWalker fileWalker = new FileWalker(cliArgs);
            var stats = fileWalker.walk();

            OutputFormatter formatter = OutputFormat.getFormatter(cliArgs.getOutputFormat());
            String result = formatter.format(stats);

            System.out.println(result);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            CLIParser.printHelp();
            System.exit(1);
        }
    }
}