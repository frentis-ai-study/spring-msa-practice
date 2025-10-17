package food.domain;

import food.domain.*;
import food.infra.AbstractEvent;
import java.time.LocalDate;
import java.util.*;
import lombok.*;

//<<< DDD / Domain Event
@Data
@ToString
public class FoodPickuped extends AbstractEvent {

    private Long id;
    private String orderId;
    private String address;
    private String customerId;

    public FoodPickuped(Deilvery aggregate) {
        super(aggregate);
    }

    public FoodPickuped() {
        super();
    }
}
//>>> DDD / Domain Event
