# Data Prep
We need to create supplier for Dish , which would provide 
List of Dishes , Dish class would like this
prepare atleast 20 dish 

```java
import java.util.List;

class Dish {
    private String name;
    private int calories;
    private double price;
    private double rating;
    private List<String> ingredients;
    private DishType dishType;
    // Getter, Setter, Contuctors 
}
enum DishType {
    VEG,NON_VEG, VEGAN
}
```