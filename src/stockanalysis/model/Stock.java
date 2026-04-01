package stockanalysis.model;

public class Stock {
    private String date;
    private double open;
    private double close;
    private double change;

    public Stock(String date, double open, double close) {
        this.date = date;
        this.open = open;
        this.close = close;
        this.change = ((close - open) / open) * 100; // percentage change
    }

    public double getChange() { return change; }

    @Override
    public String toString() {
        return date + " | Change: " + change + "%";
    }
}
