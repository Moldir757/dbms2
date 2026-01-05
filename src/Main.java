public class Main {
    public static void main(String[] args) {

        MenuItem pizza = new FoodItem("Pizza", 8.99);
        MenuItem burger = new FoodItem("Burger", 5.49);
        MenuItem cola = new DrinkItem("Cola", 2.99);

        Restaurant restaurant = new Restaurant("Food Palace");

        restaurant.addMenuItem(pizza);
        restaurant.addMenuItem(burger);
        restaurant.addMenuItem(cola);

        System.out.println("Menu sorted by price:");
        restaurant.sortByPrice();
        restaurant.displayMenu();

        System.out.println("\nSearch result:");
        System.out.println(restaurant.searchByName("Pizza"));

        Order order1 = new Order(1, pizza, 2);
        Order order2 = new Order(2, burger, 3);

        System.out.println("\nOrders:");
        System.out.println(order1);
        System.out.println(order2);

        if (order1.getTotalPrice() > order2.getTotalPrice()) {
            System.out.println("Order 1 is more expensive.");
        } else {
            System.out.println("Order 2 is more expensive.");
        }
    }
}
