public interface Exportable {

    // TODO 1: Abstract method
    String toCsv();

    // TODO 2: Default method
    default void printExport() {
        System.out.println(toCsv());
    }
}