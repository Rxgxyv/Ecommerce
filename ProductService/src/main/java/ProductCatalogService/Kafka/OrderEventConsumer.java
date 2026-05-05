package ProductCatalogService.Kafka;


import ProductCatalogService.Service.ProductService;
import ProductCatalogService.Service.ProductServiceImpl;
import common.events.OrderCreatedEvent;
import common.events.OrderItemEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderEventConsumer {
    private final ProductServiceImpl productServiceImpl;

    @KafkaListener(topics = "order-created-topic", groupId = "product-group")
    public void handleOrderCreated(OrderCreatedEvent event){
        System.out.println("EVENT RECEIVED: " + event);
        for(OrderItemEvent item : event.getItems()){
            productServiceImpl.reduceStock(
                    item.getProductId(),
                    item.getQuantity());
        }
    }
}
