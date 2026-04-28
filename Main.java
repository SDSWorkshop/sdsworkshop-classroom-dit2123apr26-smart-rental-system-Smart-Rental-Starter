public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("Ali", "0123456789");

        RentalItem item1 = new Car("C001", "Toyota Vios");
        RentalItem item2 = new Bicycle("B001", "Mountain Bike");
        RentalItem item3 = new Camera("CAM001", "Canon DSLR");

        customer.rentItem(item1, 3);
        customer.rentItem(item2, 2);
        customer.rentItem(item3, 1);
    }
}
