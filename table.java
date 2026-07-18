public class table {

    public static void main(String[] args) {

        String headerFormat = "%-15s %-20s %-5s%n";
        String rowFormat = "%-15s %-20s %-5d%n";

        System.out.printf(headerFormat, "First Name", "Last Name", "Age");
        System.out.println("---------------------------------------------");

        System.out.printf(rowFormat, "John", "Doe", 28);
        System.out.printf(rowFormat, "Ananya", "Sharma", 32);
        System.out.printf(rowFormat, "Christopher", "Mullins", 24);
    }
}