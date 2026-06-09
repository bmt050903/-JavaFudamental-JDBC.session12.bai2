public class NetworkDevice extends Asset{
    private int numberOfPorts;

    public NetworkDevice(String assetCode, String name, double purchasePrice, int numberOfPorts) {
        super(assetCode, name, purchasePrice);
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice * 0.9;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Số cổng: " + numberOfPorts);
        System.out.println("Giá trị hiện tại: " + getMarketValue());
    }
}
