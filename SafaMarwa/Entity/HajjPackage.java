package Entity;

public class HajjPackage extends TravelPackage {
    public HajjPackage(boolean vip) {
        super(vip);
    }

    @Override
    public double calculateFee() {
        return isVip() ? 785000.0 : 525000.0;
    }
}
