package Entity;

public abstract class TravelPackage {
    private boolean vip;

    public TravelPackage(boolean vip) {
        this.vip = vip;
    }

    public boolean isVip() {
        return vip;
    }

    public abstract double calculateFee();
}
