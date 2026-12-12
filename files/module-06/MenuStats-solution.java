import java.util.*;

import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.*;

/**
 * Module 6 assignment: Menu Stats (SAMPLE SOLUTION).
 * Put this file in src/main/java, next to TestPractice.java, and run main.
 */
public class MenuStats {

    // TASK 1: "Menu: name, name, name." in menu order.
    static String menuLine(List<Dish> dishes) {
        return dishes.stream()
            .map(Dish::getName)
            .collect(joining(", ", "Menu: ", "."));
    }

    // TASK 2: how many dishes of each type? Use a TreeMap so the order is stable.
    static Map<DishType, Long> countByType(List<Dish> dishes) {
        return dishes.stream()
            .collect(groupingBy(Dish::getDishType, TreeMap::new, counting()));
    }

    // TASK 3: the average price of each type.
    static Map<DishType, Double> averagePriceByType(List<Dish> dishes) {
        return dishes.stream()
            .collect(groupingBy(Dish::getDishType, TreeMap::new, averagingDouble(Dish::getPrice)));
    }

    // TASK 4: every ingredient on the menu, no repeats, A to Z.
    static List<String> allIngredients(List<Dish> dishes) {
        return dishes.stream()
            .flatMap(d -> d.getIngredients().stream())
            .distinct()
            .sorted()
            .toList();
    }

    // TASK 5: names of dishes under 500 calories (true) and the rest (false).
    static Map<Boolean, List<String>> lightAndHeavy(List<Dish> dishes) {
        return dishes.stream()
            .collect(partitioningBy(d -> d.getCalories() < 500, mapping(Dish::getName, toList())));
    }

    // TASK 6: the name of the most expensive dish of each type.
    static Map<DishType, String> priciestByType(List<Dish> dishes) {
        return dishes.stream()
            .collect(groupingBy(Dish::getDishType, TreeMap::new,
                collectingAndThen(maxBy(comparing(Dish::getPrice)), d -> d.get().getName())));
    }

    // TASK 7 (stretch): the ingredient used in the most dishes.
    static String mostUsedIngredient(List<Dish> dishes) {
        return dishes.stream()
            .flatMap(d -> d.getIngredients().stream())
            .collect(groupingBy(i -> i, counting()))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("none");
    }

    public static void main(String[] args) {
        List<Dish> dishes = DishSupplier.dishes();
        String line = menuLine(dishes);
        System.out.println(line.isEmpty() ? "1. (empty)" : "1. " + line.substring(0, Math.min(line.length(), 48)) + "...");
        System.out.println("2. " + countByType(dishes));
        System.out.print("3.");
        averagePriceByType(dishes).forEach((t, avg) -> System.out.printf(" %s=%.2f", t, avg));
        System.out.println();
        List<String> all = allIngredients(dishes);
        System.out.println("4. " + all.size() + " ingredients, first five: " + all.subList(0, Math.min(5, all.size())));
        Map<Boolean, List<String>> lh = lightAndHeavy(dishes);
        System.out.println("5. light: " + lh.getOrDefault(true, List.of()).size()
            + ", heavy: " + lh.getOrDefault(false, List.of()).size());
        System.out.println("6. " + priciestByType(dishes));
        System.out.println("7. " + mostUsedIngredient(dishes));
    }
}
