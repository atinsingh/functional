import lombok.*;

import java.util.Objects;

@Data
@Builder
public class Employee {
    private String name;
    private int employeeId;
    private double salary;
}
