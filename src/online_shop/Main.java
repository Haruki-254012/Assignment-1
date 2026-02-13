package online_shop;

public class Main {

    public static void main(String[] args) {

        Item item1 = new Item(1, "Laptop", 350000);
        Item item2 = new Item(2, "Phone", 200000);

        Customer customer1 = new Customer(1, "Alice", "alice@mail.com");

        Order order1 = new Order(1, item1, customer1, 2);
        Order order2 = new Order(2, item1, customer1, 2);

        System.out.println("Item name: " + item1.getName());
        System.out.println("Item price: " + item1.getPrice());

        System.out.println("Customer name: " + customer1.getName());
        System.out.println("Customer email: " + customer1.getEmail());

        System.out.println("Order total price: " + order1.getTotalPrice());

        if (order1.getTotalPrice() == order2.getTotalPrice()) {
            System.out.println("Orders have the same total price");
        } else {
            System.out.println("Orders have different total prices");
        }
    }
}
