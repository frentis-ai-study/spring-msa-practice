package food.domain;

import food.domain.*;
import food.infra.AbstractEvent;
import java.util.*;
import lombok.*;

@Data
@ToString
public class FoodPickuped extends AbstractEvent {

    private Long id;
    private String orderId;
    private String address;
    private String customerId;
}
