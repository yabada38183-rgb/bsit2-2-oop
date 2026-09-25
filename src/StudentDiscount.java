package semifinal;

/**
 * StudentDiscount - an INTERFACE (a list of promises).
 * Only rides that give students a discount implement this.
 */
public interface StudentDiscount {

    // TODO 1: Abstract method
    double discountedFare();

    // GIVEN: default method
    default void printDiscount() {
        System.out.printf(" Student fare : PHP %.2f%n", discountedFare());
    }
}