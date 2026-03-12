package mini.service;
import mini.model.Order;
import mini.repository.OrderRepository;

public class StatisticService {
    private OrderRepository repo;
    public StatisticService(OrderRepository repo) {
        this.repo = repo;
    }
    public double calculateRevenue(){
        return repo.findAll().stream().mapToDouble(Order::calculateTotal).sum();
    }
}