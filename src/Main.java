public class Main {
    public static void main(String[] args) {

        MenuItemDAO.addMenuItem("Pizza", 2500);
        MenuItemDAO.addMenuItem("Burger", 1800);

        System.out.println("MENU:");
        MenuItemDAO.getAllMenuItems();

        MenuItemDAO.updatePrice(1, 2700);

        MenuItemDAO.deleteMenuItem(2);
    }
}
