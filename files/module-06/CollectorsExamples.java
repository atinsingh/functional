import java.util.*;
import java.util.stream.*;

import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.*;

/**
 * Module 6 demo: every Collectors example and map vs flatMap,
 * on the menu from DishSupplier. Put this file in src/main/java and run it.
 */
public class CollectorsExamples {
    public static void main(String[] args) {
        List<Dish> dishes = DishSupplier.dishes();

        System.out.println("@@m1");
        {
            List<List<String>> boxes = dishes.stream()
                .limit(3)
                .map(Dish::getIngredients)
                .toList();
            System.out.println(boxes);
        }
        System.out.println("@@m2");
        {
            List<String> loose = dishes.stream()
                .limit(3)
                .flatMap(d -> d.getIngredients().stream())
                .toList();
            System.out.println(loose);
        }
        System.out.println("@@m3");
        {
            List<Stream<String>> mistake = dishes.stream()
                .limit(1)
                .map(d -> d.getIngredients().stream())
                .toList();
            System.out.println(mistake);
        }
        System.out.println("@@m4");
        {
            long total = dishes.stream()
                .flatMap(d -> d.getIngredients().stream())
                .count();
            long unique = dishes.stream()
                .flatMap(d -> d.getIngredients().stream())
                .distinct()
                .count();
            System.out.println(total + " ingredients in total, " + unique + " different ones");
        }
        System.out.println("@@m5");
        {
            Map<String, Long> uses = dishes.stream()
                .flatMap(d -> d.getIngredients().stream())
                .collect(groupingBy(i -> i, counting()));
            uses.entrySet().stream()
                .filter(e -> e.getValue() >= 3)
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println(e.getKey() + " is in " + e.getValue() + " dishes"));
        }
        System.out.println("@@a1");
        {
            List<String> vegNames = dishes.stream()
                .filter(d -> d.getDishType() == DishType.VEG)
                .map(Dish::getName)
                .collect(toList());
            System.out.println(vegNames);
        }
        System.out.println("@@a2");
        {
            Set<DishType> types = dishes.stream()
                .map(Dish::getDishType)
                .collect(toSet());
            System.out.println(types);
        }
        System.out.println("@@a3");
        {
            TreeSet<String> sortedVeg = dishes.stream()
                .filter(d -> d.getDishType() == DishType.VEG)
                .map(Dish::getName)
                .collect(toCollection(TreeSet::new));
            System.out.println(sortedVeg);
        }
        System.out.println("@@a4");
        {
            List<String> fixed = dishes.stream()
                .map(Dish::getName)
                .limit(3)
                .collect(toUnmodifiableList());
            System.out.println(fixed);
            try {
                fixed.add("Samosa");
            } catch (UnsupportedOperationException e) {
                System.out.println("Cannot add: this list is locked");
            }
        }
        System.out.println("@@a5");
        {
            Map<String, Double> priceOf = dishes.stream()
                .filter(d -> d.getDishType() == DishType.VEG)
                .collect(toMap(Dish::getName, Dish::getPrice));
            System.out.println(priceOf.get("Masala Dosa"));
            System.out.println(priceOf.size() + " dishes in the map");
        }
        System.out.println("@@a6");
        {
            try {
                dishes.stream().collect(toMap(Dish::getDishType, Dish::getName));
            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
            Map<DishType, String> cheapByType = dishes.stream()
                .filter(d -> d.getPrice() < 14)
                .collect(toMap(Dish::getDishType, Dish::getName, (a, b) -> a + " + " + b));
            System.out.println(cheapByType);
        }
        System.out.println("@@b1");
        {
            long vegCount = dishes.stream()
                .filter(d -> d.getDishType() == DishType.VEG)
                .collect(counting());
            System.out.println(vegCount);
        }
        System.out.println("@@b2");
        {
            int vegCalories = dishes.stream()
                .filter(d -> d.getDishType() == DishType.VEG)
                .collect(summingInt(Dish::getCalories));
            System.out.println(vegCalories);
        }
        System.out.println("@@b3");
        {
            double avgRating = dishes.stream()
                .filter(d -> d.getDishType() == DishType.VEG)
                .collect(averagingDouble(Dish::getRating));
            System.out.println(avgRating);
        }
        System.out.println("@@b4");
        {
            IntSummaryStatistics stats = dishes.stream()
                .collect(summarizingInt(Dish::getCalories));
            System.out.println(stats);
            System.out.println("Lightest dish: " + stats.getMin() + " calories");
        }
        System.out.println("@@b5");
        {
            Optional<Dish> cheapest = dishes.stream()
                .collect(minBy(comparing(Dish::getPrice)));
            Optional<Dish> heaviest = dishes.stream()
                .collect(maxBy(comparing(Dish::getCalories)));
            System.out.println(cheapest.get().getName() + ", " + cheapest.get().getPrice());
            System.out.println(heaviest.get().getName() + ", " + heaviest.get().getCalories() + " calories");
        }
        System.out.println("@@b6");
        {
            List<String> few = List.of("Masala Dosa", "Dal Makhani", "Paneer Tikka");
            System.out.println(few.stream().collect(joining()));
            System.out.println(few.stream().collect(joining(", ")));
            System.out.println(few.stream().collect(joining(", ", "Today: ", ".")));
        }
        System.out.println("@@b7");
        {
            int allCalories = dishes.stream()
                .collect(reducing(0, Dish::getCalories, Integer::sum));
            System.out.println(allCalories);
        }
        System.out.println("@@b8");
        {
            String range = dishes.stream()
                .collect(teeing(
                    minBy(comparing(Dish::getPrice)),
                    maxBy(comparing(Dish::getPrice)),
                    (min, max) -> min.get().getName() + " to " + max.get().getName()));
            System.out.println(range);
        }
        System.out.println("@@c1");
        {
            Map<DishType, List<Dish>> byType = dishes.stream()
                .collect(groupingBy(Dish::getDishType));
            System.out.println(byType.keySet());
            System.out.println(byType.get(DishType.VEGAN));
        }
        System.out.println("@@c2");
        {
            Map<DishType, Long> countByType = dishes.stream()
                .collect(groupingBy(Dish::getDishType, counting()));
            System.out.println(countByType);
        }
        System.out.println("@@c3");
        {
            Map<DishType, List<String>> namesByType = dishes.stream()
                .collect(groupingBy(Dish::getDishType, mapping(Dish::getName, toList())));
            System.out.println(namesByType.get(DishType.VEG));
        }
        System.out.println("@@c4");
        {
            Map<DishType, Double> avgByType = dishes.stream()
                .collect(groupingBy(Dish::getDishType, averagingDouble(Dish::getRating)));
            avgByType.forEach((type, avg) -> System.out.printf("%s %.2f%n", type, avg));
        }
        System.out.println("@@c5");
        {
            Map<String, Long> bands = dishes.stream()
                .collect(groupingBy(
                    d -> d.getPrice() < 12 ? "Budget" : d.getPrice() <= 17 ? "Mid" : "Premium",
                    TreeMap::new,
                    counting()));
            System.out.println(bands);
        }
        System.out.println("@@c6");
        {
            Map<DishType, String> priciest = dishes.stream()
                .collect(groupingBy(Dish::getDishType,
                    collectingAndThen(maxBy(comparing(Dish::getPrice)), d -> d.get().getName())));
            System.out.println(priciest.get(DishType.VEG) + " / " + priciest.get(DishType.NON_VEG));
        }
        System.out.println("@@c7");
        {
            Map<DishType, List<String>> keepShelves = dishes.stream()
                .collect(groupingBy(Dish::getDishType, TreeMap::new,
                    filtering(d -> d.getRating() >= 4.7, mapping(Dish::getName, toList()))));
            Map<DishType, List<String>> loseShelves = dishes.stream()
                .filter(d -> d.getRating() >= 4.7)
                .collect(groupingBy(Dish::getDishType, TreeMap::new, mapping(Dish::getName, toList())));
            System.out.println(keepShelves.get(DishType.VEGAN) + " vs " + loseShelves.get(DishType.VEGAN));
            System.out.println(keepShelves.keySet() + " vs " + loseShelves.keySet());
        }
        System.out.println("@@c8");
        {
            Map<DishType, TreeSet<String>> ingredientsByType = dishes.stream()
                .collect(groupingBy(Dish::getDishType,
                    flatMapping(d -> d.getIngredients().stream(), toCollection(TreeSet::new))));
            System.out.println(ingredientsByType.get(DishType.VEGAN));
            System.out.println(ingredientsByType.get(DishType.VEG).size() + " different veg ingredients");
        }
        System.out.println("@@c9");
        {
            Map<Boolean, List<String>> under15 = dishes.stream()
                .collect(partitioningBy(d -> d.getPrice() < 15, mapping(Dish::getName, toList())));
            Map<Boolean, Long> howMany = dishes.stream()
                .collect(partitioningBy(d -> d.getPrice() < 15, counting()));
            System.out.println(howMany);
            System.out.println(under15.get(true));
        }
        System.out.println("@@c10");
        {
            Map<DishType, Map<String, Long>> nested = dishes.stream()
                .collect(groupingBy(Dish::getDishType, TreeMap::new,
                    groupingBy(d -> d.getRating() >= 4.7 ? "Top" : "Good", TreeMap::new, counting())));
            System.out.println(nested);
        }
    }
}
