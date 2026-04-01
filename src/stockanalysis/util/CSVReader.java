package stockanalysis.util;

import stockanalysis.model.*;

import java.io.*;
import java.util.*;

public class CSVReader {

    public static List<Stock> readStocks(String filePath) {
        List<Stock> stocks = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");

                String date = values[0];
                double open = Double.parseDouble(values[1]);
                double close = Double.parseDouble(values[4]);

                stocks.add(new Stock(date, open, close));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return stocks;
    }
}
