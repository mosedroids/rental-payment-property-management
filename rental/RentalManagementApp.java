package rental;

public class RentalManagementApp {
    public static void main(String[] args) {
        RentalProperty prop1 = new RentalProperty("Selamawit Bekele", 8500.0, 12, "Bole-Apt-2B", 17000.0);
        RentalProperty prop2 = new RentalProperty("Dawit Tadesse", 12000.0, 6, "Kazanchis-Shop-4", 12000.0);
        RentalProperty prop3 = new RentalProperty("Hanna Kebede", 6500.0, 12, "CMC-Studio-1A", 6500.0);

        System.out.println(prop1.dispRentalInfo());
        System.out.println(prop2.dispRentalInfo());
        System.out.println(prop3.dispRentalInfo());
    }
}