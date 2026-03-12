package mini.service;


import mini.exception.InvalidOrderIdException;
import mini.model.MenuItem;
import mini.model.Order;
import mini.repository.OrderRepository;

public class OrderService {
    private OrderRepository repo;
    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }
    public Order createOrder(String id){
        Order order = new Order(id);
        repo.add(order);
        return order;
    }
    public void addItem(String orderId, MenuItem item, int qty) throws InvalidOrderIdException {
        Order order = repo.findById(orderId).orElseThrow(() -> new InvalidOrderIdException("ko tìm thấy đơn"));
        order.addItem(item, qty);
    }
    public double calculateTotal(String orderId) throws InvalidOrderIdException {
        Order order = repo.findById(orderId).orElseThrow(() -> new InvalidOrderIdException("ko tìm thay đơn"));
        return order.calculateTotal();
    }
}