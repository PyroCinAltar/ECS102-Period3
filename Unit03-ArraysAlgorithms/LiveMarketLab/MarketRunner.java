package LiveMarketLab;

public class MarketRunner {
    public static void main(String[] args) {
        PriceFeed feed = new PriceFeed("NFLX");
        MarketMonitor market = new MarketMonitor();
        int count = 0;

        try {
            
            while (count !=50){
                double price=feed.fetchPrice();
                market.processTick(price);
                System.out.println("\n"+market);
                Thread.sleep(5); // pauses execution, givin in (long ms, int nanos)
                count++;
            }
        } catch (Exception e) {

        }

    }
}
