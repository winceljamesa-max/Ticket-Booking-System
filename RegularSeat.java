public class RegularSeat extends Seat {

    public RegularSeat(String seatNumber, double basePrice) {
        super(seatNumber, "Regular", basePrice);
    }

    @Override
    public double getPrice() {
        return getBasePrice();
    }
}
