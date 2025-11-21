package practice;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;

public class FetchPublicGSheet {

    public static Map<String, String> getKeyValueRow(String spreadsheetId, String sheetGid, String uniqueData) throws Exception {
        String csvUrl = "https://docs.google.com/spreadsheets/d/" + spreadsheetId + "/export?format=csv&gid=" + sheetGid;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new URL(csvUrl).openStream()))) {
            String line;
            String[] previousRow = null;

            while ((line = br.readLine()) != null) {
                String[] currentRow = line.split(",", -1); // -1 to include trailing empty strings
                
                // Check if uniqueData exists anywhere in the current row
                boolean found = false;
                for (String cell : currentRow) {
                    if (cell.equals(uniqueData)) {
                        found = true;
                        break;
                    }
                }

                if (found) {
                    if (previousRow == null) {
                        throw new Exception("No row above unique data row to use as keys.");
                    }

                    // Build map using previousRow as keys and currentRow as values
                    Map<String, String> result = new LinkedHashMap<>();
                    int length = Math.min(previousRow.length, currentRow.length);
                    for (int i = 0; i < length; i++) {
                        result.put(previousRow[i], currentRow[i]);
                    }
                    return result;
                }

                previousRow = currentRow;  // Save current row as previous for next iteration
            }
        }

        // If uniqueData not found
        return null;
    }

    public static void main(String[] args) throws Exception {
        String spreadsheetId = "1d-IOQNhiHnmQ9K0nVAkSlMcpyMZ6J4rirO_C3UesgR4";
        String sheetGid = "1170654347";
        String uniqueData = "TC_TR_02";

        Map<String, String> keyValueMap = getKeyValueRow(spreadsheetId, sheetGid, uniqueData);

        if (keyValueMap == null) {
            System.out.println("Unique data '" + uniqueData + "' not found or no row above it.");
        } else {
            System.out.println("Keys from row above and values from the matching row:");
            keyValueMap.forEach((k, v) -> System.out.println(k + " = " + v));
        }
    }
}
