package stockanalysis.util;

import stockanalysis.model.*;

import java.io.*;
import java.util.*;

/**
 * Utility class for reading stock data from CSV files.
 *
 * <p>This class provides functionality to parse stock market datasets
 * and convert each record into a {@link Stock} object. It extracts
 * relevant fields such as date, opening price, and closing price,
 * and relies on the Stock class to compute percentage change.</p>
 *
 * <p>The expected CSV format includes the following columns:
 * Date, Open, High, Low, Close, Adj Close, Volume</p>
 *
 * This class is part of the input/output layer of the system.
 */
public class CSVReader {

    /**
     * Reads stock data from a CSV file and returns a list of Stock objects.
     *
     * <p>The method skips the header row and processes each subsequent line,
     * extracting the date, opening price, and closing price. These values are
     * used to construct Stock objects.</p>
     *
     * @param filePath the path to the CSV file
     * @return a list of Stock objects parsed from the file
     */
    public static List<Stock> readStocks(String filePath) {

        List<Stock> stocks = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            // Skip header row
            br.readLine();

            // Read each line and parse values
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");

                String date = values[0];
                double open = Double.parseDouble(values[1]);
                double close = Double.parseDouble(values[4]);

                stocks.add(new Stock(date, open, close));
            }

        } catch (Exception e) {
            // Print stack trace for debugging purposes
            e.printStackTrace();
        }

        return stocks;
    }
}