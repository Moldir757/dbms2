import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Restaurant {

    private String name;
    private ArrayList<MenuItem> menu = new ArrayList<>();

    public Restaurant(String name) {
        this.name = name;
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    // SEARCH
    public MenuItem searchByName(String name) {
        for (MenuItem item : menu) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    // FILTER
    public ArrayList<MenuItem> filterByPrice(double maxPrice) {
        ArrayList<MenuItem> result = new ArrayList<>();
        for (MenuItem item : menu) {
            if (item.getPrice() <= maxPrice) {
                result.add(item);
            }
        }
        return result;
    }

    // SORT
    public void sortByPrice() {
        Collections.sort(menu, Comparator.comparingDouble(MenuItem::getPrice));
    }

    public void displayMenu() {
        for (MenuItem item : menu) {
            System.out.println(item);
        }
    }
}

