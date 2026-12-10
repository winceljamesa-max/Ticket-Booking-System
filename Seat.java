public abstract class Seat implements Bookable {
    private String seatNumber;
    private String seatType;
    private double basePrice;
    private boolean booked;

    public Seat(String seatNumber, String seatType, double basePrice) {
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.basePrice = basePrice;
        this.booked = false; 
    }

    public abstract double getPrice();

    @Override
    public boolean book() {
        if (booked) {
            return false;
        }
        booked = true;
        return true;
    }

    @Override
    public boolean cancel() {
        if (!booked) {
            return false;
        }
        booked = false;
        return true;
    }

    public String getSeatNumber() { return seatNumber; }
    public String getSeatType() { return seatType; }
    protected double getBasePrice() { return basePrice; }
    public boolean isBooked() { return booked; }
    public String getStatus() { return booked ? "Booked" : "Open"; }

    public void displayInfo() {
        System.out.printf("%-6s %-8s PHP %8.2f  %s%n",
                seatNumber, seatType, getPrice(), getStatus());
    }
}
