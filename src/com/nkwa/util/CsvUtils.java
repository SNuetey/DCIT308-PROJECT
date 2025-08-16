package com.nkwa.util;

import java.util.ArrayList;
import java.util.List;

public class CsvUtils {

    // Split a CSV line into fields
    public static String[] splitCsv(String line) {
        List<String> out = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                inQuotes = !inQuotes; // toggle quote state
            } else if (c == ',' && !inQuotes) {
                out.add(sb.toString());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }
        out.add(sb.toString()); // add last field
        return out.toArray(new String[0]);
    }

    // Escape a string for CSV (wrap in quotes if needed)
    public static String escape(String s) {
        if (s == null) return "";
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            return "\"" + s.replace("\"", "\"\"") + "\"";
        }
        return s;
    }

    // Simple test
    public static void main(String[] args) {
        String line = "Hello,\"World, Test\",123,\"He said \"\"Hi!\"\"\"";
        String[] fields = splitCsv(line);

        System.out.println("Split CSV:");
        for (String field : fields) {
            System.out.println(field);
        }

        System.out.println("\nEscaped CSV fields:");
        for (String field : fields) {
            System.out.println(escape(field));
        }
    }
}
