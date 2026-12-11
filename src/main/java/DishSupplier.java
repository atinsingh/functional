import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DishSupplier {
    public static List<Dish> dishes() {
        return Arrays.asList(
                Dish.builder()
                        .name("Paneer Tikka").calories(320).price(14.99).rating(4.7)
                        .ingredients(List.of("Paneer", "Yogurt", "Bell pepper", "Garam masala"))
                        .dishType(DishType.VEG).build(),

                Dish.builder()
                        .name("Chana Masala").calories(380).price(12.99).rating(4.5)
                        .ingredients(List.of("Chickpeas", "Tomato", "Onion", "Cumin"))
                        .dishType(DishType.VEG).build(),

                Dish.builder()
                        .name("Vegetable Biryani").calories(460).price(13.99).rating(4.4)
                        .ingredients(List.of("Basmati rice", "Carrot", "Peas", "Mint"))
                        .dishType(DishType.VEG).build(),

                Dish.builder()
                        .name("Masala Dosa").calories(350).price(11.49).rating(4.8)
                        .ingredients(List.of("Rice", "Urad dal", "Potato", "Mustard seeds"))
                        .dishType(DishType.VEG).build(),

                Dish.builder()
                        .name("Dal Makhani").calories(420).price(13.49).rating(4.7)
                        .ingredients(List.of("Black lentils", "Kidney beans", "Butter", "Cream"))
                        .dishType(DishType.VEG).build(),

                Dish.builder()
                        .name("Margherita Pizza").calories(720).price(16.99).rating(4.6)
                        .ingredients(List.of("Pizza dough", "Tomato", "Mozzarella", "Basil"))
                        .dishType(DishType.VEG).build(),

                Dish.builder()
                        .name("Mushroom Risotto").calories(510).price(17.49).rating(4.3)
                        .ingredients(List.of("Arborio rice", "Mushrooms", "Vegetable broth", "Butter"))
                        .dishType(DishType.VEG).build(),

                Dish.builder()
                        .name("Falafel Wrap").calories(440).price(10.99).rating(4.2)
                        .ingredients(List.of("Chickpeas", "Pita", "Tahini", "Lettuce"))
                        .dishType(DishType.VEGAN).build(),

                Dish.builder()
                        .name("Butter Chicken").calories(610).price(18.99).rating(4.8)
                        .ingredients(List.of("Chicken", "Tomato", "Butter", "Cream"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Lamb Rogan Josh").calories(580).price(21.99).rating(4.6)
                        .ingredients(List.of("Lamb", "Yogurt", "Ginger", "Kashmiri chili"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Chicken Biryani").calories(680).price(16.99).rating(4.7)
                        .ingredients(List.of("Chicken", "Basmati rice", "Onion", "Mint"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Beef Burger").calories(750).price(15.49).rating(4.3)
                        .ingredients(List.of("Beef", "Bun", "Cheddar", "Pickles"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Turkey Sandwich").calories(390).price(9.99).rating(4.1)
                        .ingredients(List.of("Turkey", "Sourdough", "Lettuce", "Mustard"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Pork Tacos").calories(540).price(14.49).rating(4.5)
                        .ingredients(List.of("Pork", "Corn tortillas", "Onion", "Cilantro"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Chicken Shawarma").calories(590).price(13.99).rating(4.6)
                        .ingredients(List.of("Chicken", "Pita", "Garlic sauce", "Pickles"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Grilled Salmon").calories(410).price(23.99).rating(4.8)
                        .ingredients(List.of("Salmon", "Lemon", "Olive oil", "Dill"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Fish and Chips").calories(820).price(17.99).rating(4.4)
                        .ingredients(List.of("Cod", "Potato", "Flour", "Malt vinegar"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Tuna Poke Bowl").calories(490).price(18.49).rating(4.5)
                        .ingredients(List.of("Tuna", "Rice", "Avocado", "Soy sauce"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Goan Fish Curry").calories(430).price(19.49).rating(4.7)
                        .ingredients(List.of("Snapper", "Coconut milk", "Tamarind", "Turmeric"))
                        .dishType(DishType.NON_VEG).build(),

                Dish.builder()
                        .name("Trout Almondine").calories(470).price(22.49).rating(4.6)
                        .ingredients(List.of("Trout", "Almonds", "Butter", "Lemon"))
                        .dishType(DishType.NON_VEG).build()
        );
    }
}
