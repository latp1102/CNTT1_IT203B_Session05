package mini.repository;
import mini.model.MenuItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MenuRepository {
    private List<MenuItem> menu = new ArrayList<>();
    public void add(MenuItem item){
        menu.add(item);
    }
    public List<MenuItem> findAll(){
        return menu;
    }
    public Optional<MenuItem> findById(String id){
        return menu.stream().filter(i -> i.getId().equals(id)).findFirst();
    }
    public void delete(String id){
        menu.removeIf(i -> i.getId().equals(id));
    }
}