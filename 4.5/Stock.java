public class Stock {
    // 数据域
    private String symbol;       // 股票代码
    private String name;         // 股票名称
    private double previousPrice; // 前一日收盘价
    private double currentPrice;  // 当前价格
    
    public Stock(String symbol, String name) {
        this.symbol = symbol;
        this.name = name;
        this.previousPrice = 0.0;
        this.currentPrice = 0.0;
    }
    
    public String getSymbol() {
        return symbol;
    }
    
    public String getName() {
        return name;
    }
    
    public double getPreviousPrice() {
        return previousPrice;
    }
    
    public double getCurrentPrice() {
        return currentPrice;
    }
    
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setPreviousPrice(double previousPrice) {
        this.previousPrice = previousPrice;
    }
    
    public void setCurrentPrice(double currentPrice) {
        this.currentPrice = currentPrice;
    }
    
    public double getChangePercent() {
        if (previousPrice == 0) {
            return 0; // 避免除零错误
        }
        return (currentPrice - previousPrice) / previousPrice * 100;
    }
}

class StockTest {
    public static void main(String[] args) {

        Stock stock = new Stock("600000", "浦发银行");

        stock.setPreviousPrice(25.5);
        stock.setCurrentPrice(28.6);

        System.out.println("=== 股票信息 ===");
        System.out.println("股票代码: " + stock.getSymbol());
        System.out.println("股票名称: " + stock.getName());
        System.out.println("前一日收盘价: " + stock.getPreviousPrice());
        System.out.println("当前价格: " + stock.getCurrentPrice());
        System.out.println("价格变化百分比: " + String.format("%.2f%%", stock.getChangePercent()));
    }
}