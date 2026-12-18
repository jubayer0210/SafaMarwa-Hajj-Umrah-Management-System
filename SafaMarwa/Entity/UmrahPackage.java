package Entity;

public class UmrahPackage extends TravelPackage {
    public UmrahPackage(boolean vip) {
        super(vip);
    }

    @Override
    public double calculateFee() {
        return isVip() ? 235000.0 : 145000.0;
    }
}
