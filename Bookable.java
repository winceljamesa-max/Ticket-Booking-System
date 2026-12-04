public interface Bookable {
    boolean book();    // returns false if it could not be booked
    boolean cancel();  // returns false if it was not booked
}
