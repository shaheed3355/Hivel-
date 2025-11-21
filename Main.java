import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/**
 * Main class that reads JSON file, parses it, computes Y values and constant C.
 */
public class Main {
    
    public static void main(String[] args) {
        try {
            // Read the JSON file from resources
            String jsonContent = readFile("src/main/resources/input.json");
            
            // Parse the JSON to extract base-value pairs
            List<JSONParser.BaseValuePair> pairs = JSONParser.parseYValues(jsonContent);
            
            // Compute Y values: Y = base ^ value
            int[] yValues = new int[pairs.size()];
            for (int i = 0; i < pairs.size(); i++) {
                JSONParser.BaseValuePair pair = pairs.get(i);
                yValues[i] = (int) Math.pow(pair.base, pair.value);
            }
            
            // Compute constant C = sum(Y)
            int c = 0;
            for (int y : yValues) {
                c += y;
            }
            
            // Print results
            System.out.print("Decoded Y Values: [");
            for (int i = 0; i < yValues.length; i++) {
                System.out.print(yValues[i]);
                if (i < yValues.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
            System.out.println("Constant C = " + c);
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Reads a file and returns its content as a string.
     * 
     * @param filePath Path to the file
     * @return File content as a string
     * @throws IOException If file cannot be read
     */
    private static String readFile(String filePath) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        return content.toString();
    }
}

