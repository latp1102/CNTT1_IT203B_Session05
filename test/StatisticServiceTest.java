package mini.test;

import mini.model.Food;
import mini.model.Order;
import org.junit.jupiter.api.Test;
import mini.repository.OrderRepository;
import mini.service.StatisticService;
import static org.junit.jupiter.api.Assertions.*;

public class StatisticServiceTest {
    @Test
    void testCalculateRevenue() {
        OrderRepository repo = new OrderRepository();
        Order order1 = new Order("O01");
        order1.addItem(new Food("F01","Burger",50000),2);
        Order order2 = new Order("O02");
        order2.addItem(new Food("F02","Pizza",70000),1);
        repo.add(order1);
        repo.add(order2);
        StatisticService service = new StatisticService(repo);
        double revenue = service.calculateRevenue();
        assertEquals(170000, revenue);

    }

}
