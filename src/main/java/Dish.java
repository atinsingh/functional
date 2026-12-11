import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Dish {
    private String name;
    private int calories;
    private double price;
    private double rating;
    private List<String> ingredients;
    private DishType dishType;
}
