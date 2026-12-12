import java.util.List;

/**
 * Module 1 assignment: The Menu Report (SAMPLE SOLUTION).
 *
 * Put this file next to TestPractice.java in src/main/java.
 * It uses Dish, DishType and DishSupplier from the class repo.
 */
public class MenuReport {

    // TASK 1: read it out loud. "Veg dishes, rated above 4.4, their names, sorted, as a list."
    static List<String> topVegDishes(List<Dish> dishes) {
        return dishes.stream()
            .filter(d -> d.getDishType() == DishType.VEG)
            .filter(d -> d.getRating() > 4.4)
            .map(d -> d.getName())
            .sorted()
            .toList();
    }

    // TASK 2: "Non-veg dishes, count them."
    static long nonVegCount(List<Dish> dishes) {
        return dishes.stream()
            .filter(d -> d.getDishType() == DishType.NON_VEG)
            .count();
    }

    // TASK 3: "Veg dishes, their prices, added up."
    static double vegMenuTotal(List<Dish> dishes) {
        return dishes.stream()
            .filter(d -> d.getDishType() == DishType.VEG)
            .mapToDouble(d -> d.getPrice())
            .sum();
    }

    // TASK 4: pure. Everything the method needs comes in as a parameter.
    static double priceWithTax(double price, double rate) {
        return price * (1 + rate);
    }

    public static void main(String[] args) {
        List<Dish> dishes = DishSupplier.dishes();
        System.out.println("Top veg dishes: " + topVegDishes(dishes));
        System.out.println("Non-veg dishes: " + nonVegCount(dishes));
        System.out.printf("Veg menu total: %.2f%n", vegMenuTotal(dishes));
        System.out.printf("Price with tax: %.2f%n", priceWithTax(100.0, 0.13));
    }
}
