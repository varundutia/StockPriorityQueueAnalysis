package stockanalysis.model;

/**
 * Represents a stock record containing price information for a given date.
 *
 * <p>This class stores the opening and closing prices of a stock and computes
 * the percentage price change, which is used as the priority value in the
 * priority queue implementations.</p>
 *
 * <p>The percentage change is calculated using the formula:
 * (Close - Open) / Open * 100</p>
 *
 * This class is part of the model layer of the system.
 */
public class Stock {

    /** The trading date of the stock record */
    private String date;

    /** Opening price of the stock */
    private double open;

    /** Closing price of the stock */
    private double close;

    /** Percentage price change calculated from open and close values */
    private double change;

    /**
     * Constructs a Stock object with the given date, opening price, and closing price.
     *
     * @param date  the trading date
     * @param open  the opening price
     * @param close the closing price
     */
    public Stock(String date, double open, double close) {
        this.date = date;
        this.open = open;
        this.close = close;
        this.change = ((close - open) / open) * 100;
    }

    /**
     * Returns the percentage price change of the stock.
     *
     * @return the computed percentage change
     */
    public double getChange() {
        return change;
    }

    /**
     * Returns a string representation of the stock record.
     *
     * @return formatted string containing date and percentage change
     */
    @Override
    public String toString() {
        return date + " | Change: " + change + "%";
    }
}