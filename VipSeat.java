public class VipSeat extends Seat {
    private static final double VIP_SURCHARGE = 150.00;

    public VipSeat(String seatNumber, double basePrice) {
        super(seatNumber, "VIP", basePrice);
    }

    @Override
    public double getPrice() {
        return getBasePrice() + VIP_SURCHARGE;
    }
}
