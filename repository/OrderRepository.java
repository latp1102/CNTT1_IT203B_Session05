package mini.repository;

import mini.model.Order;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderRepository {
    private List<Order> orders = new ArrayList<>();
    public void add(Order order){
        orders.add(order);
    }
    public List<Order> findAll(){
        return orders;
    }
    public Optional<Order> findById(String id){
        return orders.stream().filter(o -> o.getId().equals(id)).findFirst();
    }
}
