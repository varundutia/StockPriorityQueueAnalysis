import util.CSVReader;
import model.Stock;
import experiment.ExperimentRunner;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        String filePath = "src/data/AAPL.csv"; // use one dataset file

        List<Stock> stocks = CSVReader.readStocks(filePath);

        System.out.println("Loaded records: " + stocks.size());

        ExperimentRunner.run(stocks);
    }
}
