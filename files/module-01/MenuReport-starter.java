import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Module 1 assignment: The Menu Report (STARTER).
 *
 * Put this file next to TestPractice.java in src/main/java.
 * It uses Dish, DishType and DishSupplier from the class repo.
 *
 * Every method below works, but it is written step by step.
 * Your job: rewrite Tasks 1 to 3 with a stream pipeline,
 * and fix Task 4 so the method is pure.
 *
 * The printed output must stay exactly the same.
 */
public class MenuReport {

    // TASK 1: names of VEG dishes rated above 4.4, in A-Z order.
    static List<String> topVegDishes(List<Dish> dishes) {
        List<String> names = new ArrayList<>();
        for (Dish d : dishes) {
            if (d.getDishType() == DishType.VEG) {
                if (d.getRating() > 4.4) {
                    names.add(d.getName());
                }
            }
        }
        Collections.sort(names);
        return names;
    }

    // TASK 2: how many dishes are NON_VEG?
    static long nonVegCount(List<Dish> dishes) {
        long count = 0;
        for (int i = 0; i < dishes.size(); i++) {
            if (dishes.get(i).getDishType() == DishType.NON_VEG) {
                count++;
            }
        }
        return count;
    }

    // TASK 3 (stretch): what do all the VEG dishes cost together?
    static double vegMenuTotal(List<Dish> dishes) {
        double sum = 0;
        for (Dish d : dishes) {
            if (d.getDishType() == DishType.VEG) {
                sum = sum + d.getPrice();
            }
        }
        return sum;
    }

    // TASK 4: this method is NOT pure. Its answer depends on a field
    // that any other code can change. Make it pure.
    static double taxRate = 0.13;

    static double priceWithTax(double price) {
        return price * (1 + taxRate);
    }

    public static void main(String[] args) {
        List<Dish> dishes = DishSupplier.dishes();
        System.out.println("Top veg dishes: " + topVegDishes(dishes));
        System.out.println("Non-veg dishes: " + nonVegCount(dishes));
        System.out.printf("Veg menu total: %.2f%n", vegMenuTotal(dishes));
        System.out.printf("Price with tax: %.2f%n", priceWithTax(100.0));
    }
}
