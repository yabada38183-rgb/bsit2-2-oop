package semifinal;

/**
 * Tricycle - a child of Ride that ALSO gives a student discount.
 *
 * Fare: PHP 20.00 for the first 2 km, then PHP 8.00 per extra km.
 * Students get 20% off.
 */
public class Tricycle extends Ride implements StudentDiscount {

    // GIVEN: constructor
    public Tricycle(String passenger, double km) {
        super(passenger, km);
    }

    // TODO 5a: Calculate fare
    @Override
    public double fare() {
        if (getKm() <= 2) {
            return 20.00;
        }

        return 20.00 + (getKm() - 2) * 8.00;
    }

    // TODO 5b: Vehicle name
    @Override
    public String vehicle() {
        return "Tricycle";
    }

    // TODO 5c: Student discount
    @Override
    public double discountedFare() {
        return fare() * 0.80;
    }
}