import java.util.*;
import java.util.stream.Stream;


public class TestPractice {
    public static void main(String[] args) {
        List<Dish> dishes = DishSupplier.dishes();  // Any question
        //Stream API
        // Find out how may veg dishes
        int count = 0;
//        Stream<Object> stream = Stream.builder().add("Karan").build();
//        Stream<String> generated = Stream.generate(() -> "Echo");
//        stream.forEach(System.out::println);


        for (Dish dish : dishes) {
            if(dish.getDishType() == DishType.VEG){
                count++;
            }
        }
        System.out.println(count);

        long counted = dishes.stream().filter(d -> d.getDishType() == DishType.VEG).filter(d->d.getRating()>4.4).count();

        System.out.println(counted);
    }

}
