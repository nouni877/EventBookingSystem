package eventbooking.model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVHandler {

    // Write a single line to a CSV file
    public static void writeLine(String fileName, String line) {
        try (FileWriter fw = new FileWriter(fileName, true)) {
            fw.write(line + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read all lines from a CSV file
    public static List<String[]> readAll(String fileName) {
        List<String[]> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                data.add(line.split(","));
            }
        } catch (IOException e) {
            // File might not exist yet — no problem
        }
        return data;
    }
}
