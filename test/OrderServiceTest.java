package mini.test;

import mini.exception.InvalidOrderIdException;
import mini.model.Food;
import mini.model.MenuItem;
import mini.model.Order;
import org.junit.jupiter.api.Test;
import mini.repository.OrderRepository;
import mini.service.OrderService;
import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {
    @Test
    void testCalculateTotal() throws InvalidOrderIdException {
        OrderRepository repo = new OrderRepository();
        OrderService service = new OrderService(repo);
        Order order = service.createOrder("O01");
        MenuItem burger = new Food("F01","Burger",50000);
        service.addItem("O01", burger, 2);
        double total = service.calculateTotal("O01");
        assertEquals(100000, total);
    }

}
