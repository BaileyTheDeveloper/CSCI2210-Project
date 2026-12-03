package realestate;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads and writes simple CSV files. Values containing commas, quotes or line breaks are quoted.
 */
final class CsvFile {
    private CsvFile() {
    }

    /**
     * Reads every data row of a CSV file, skipping the header row and blank lines.
     */
    static List<String[]> read(Path file) throws IOException {
        String text = new String(Files.readAllBytes(file), StandardCharsets.UTF_8);
        if (!text.isEmpty() && text.charAt(0) == '\uFEFF') {
            text = text.substring(1);
        }

        List<String[]> rows = new ArrayList<>();
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;
        boolean rowHasContent = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (inQuotes) {
                if (c == '"' && i + 1 < text.length() && text.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else if (c == '"') {
                    inQuotes = false;
                } else {
                    field.append(c);
                }
            } else if (c == '"') {
                inQuotes = true;
                rowHasContent = true;
            } else if (c == ',') {
                fields.add(field.toString());
                field.setLength(0);
                rowHasContent = true;
            } else if (c == '\n' || c == '\r') {
                if (c == '\r' && i + 1 < text.length() && text.charAt(i + 1) == '\n') {
                    i++;
                }
                if (rowHasContent) {
                    fields.add(field.toString());
                    rows.add(fields.toArray(new String[0]));
                }
                fields.clear();
                field.setLength(0);
                rowHasContent = false;
            } else {
                field.append(c);
                rowHasContent = true;
            }
        }
        if (rowHasContent) {
            fields.add(field.toString());
            rows.add(fields.toArray(new String[0]));
        }

        if (!rows.isEmpty()) {
            rows.remove(0);
        }
        return rows;
    }

    /**
     * Writes a header and rows to a CSV file. The file is written to a temporary file first so a
     * failed write cannot leave a half-written data file behind.
     */
    static void write(Path file, String[] header, List<String[]> rows) throws IOException {
        StringBuilder out = new StringBuilder();
        appendRow(out, header);
        for (String[] row : rows) {
            appendRow(out, row);
        }

        Path temp = file.resolveSibling(file.getFileName() + ".tmp");
        Files.write(temp, out.toString().getBytes(StandardCharsets.UTF_8));
        Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
    }

    private static void appendRow(StringBuilder out, String[] row) {
        for (int i = 0; i < row.length; i++) {
            if (i > 0) {
                out.append(',');
            }
            out.append(escape(row[i]));
        }
        out.append("\r\n");
    }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }
        if (value.indexOf(',') >= 0 || value.indexOf('"') >= 0
                || value.indexOf('\n') >= 0 || value.indexOf('\r') >= 0) {
            return '"' + value.replace("\"", "\"\"") + '"';
        }
        return value;
    }
}
