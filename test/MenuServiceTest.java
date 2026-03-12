package mini.test;

import mini.model.Food;
import mini.model.MenuItem;
import mini.repository.MenuRepository;
import mini.service.MenuService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
public class MenuServiceTest {
    @Test
    void testAddItem() {
        MenuRepository repo = new MenuRepository();
        MenuService service = new MenuService(repo);
        MenuItem food = new Food("F01","Burger",50000);
        service.addItem(food);
        List<MenuItem> list = service.getAll();
        assertEquals(1, list.size());
        assertEquals("Burger", list.get(0).getName());
    }
}