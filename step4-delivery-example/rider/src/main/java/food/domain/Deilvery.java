package food.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import food.RiderApplication;
import food.domain.DeliveryConfirmed;
import food.domain.FoodPickuped;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Deilvery_table")
@Data
//<<< DDD / Aggregate Root
public class Deilvery {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String orderId;

    private String address;

    private String customerId;

    private String status;

    @PostPersist
    public void onPostPersist() {
        FoodPickuped foodPickuped = new FoodPickuped(this);
        foodPickuped.publishAfterCommit();

        DeliveryConfirmed deliveryConfirmed = new DeliveryConfirmed(this);
        deliveryConfirmed.publishAfterCommit();
    }

    public static DeilveryRepository repository() {
        DeilveryRepository deilveryRepository = RiderApplication.applicationContext.getBean(
            DeilveryRepository.class
        );
        return deilveryRepository;
    }

    //<<< Clean Arch / Port Method
    public static void loadDeliveryInfo(CookStarted cookStarted) {
        //implement business logic here:

        /** Example 1:  new item 
        Deilvery deilvery = new Deilvery();
        repository().save(deilvery);

        */

        /** Example 2:  finding and process
        

        repository().findById(cookStarted.get???()).ifPresent(deilvery->{
            
            deilvery // do something
            repository().save(deilvery);


         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void loadDeliveryInfo(OrderPlaced orderPlaced) {
        //implement business logic here:

        /** Example 1:  new item 
        Deilvery deilvery = new Deilvery();
        repository().save(deilvery);

        */

        /** Example 2:  finding and process
        

        repository().findById(orderPlaced.get???()).ifPresent(deilvery->{
            
            deilvery // do something
            repository().save(deilvery);


         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
