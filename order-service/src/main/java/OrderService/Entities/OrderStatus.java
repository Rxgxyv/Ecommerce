package OrderService.Entities;


//CREATED → CONFIRMED → SHIPPED → DELIVERED
public enum OrderStatus {
    CREATED,
    CONFIRMED,
    PAID,
    CANCELLED,
    SHIPPED,
    DELIVERED
}
