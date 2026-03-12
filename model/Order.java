package mini.model;

import java.util.HashMap;
import java.util.Map;

public class Order {
    private String id;
    private Map<MenuItem, Integer> items = new HashMap<>();
    private OrderStatus status;
    public Order(String id) {
        this.id = id;
        this.status = OrderStatus.PENDING;
    }
    public void addItem(MenuItem item, int quantity){
        items.put(item, quantity);
    }
    public double calculateTotal(){
        double total = 0;
        for(Map.Entry<MenuItem, Integer> entry : items.entrySet()){
            total += entry.getKey().calculatePrice() * entry.getValue();
        }
        return total;
    }
    public String getId() {
        return id;
    }
    public OrderStatus getStatus() {
        return status;
    }
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    public Map<MenuItem, Integer> getItems() {
        return items;
    }
}
