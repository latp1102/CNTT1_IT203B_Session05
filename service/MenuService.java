package mini.service;

import mini.model.MenuItem;
import mini.repository.MenuRepository;

import java.util.List;
import java.util.stream.Collectors;

public class MenuService {
    private MenuRepository repo;
    public MenuService(MenuRepository repo) {
        this.repo = repo;
    }
    public void addItem(MenuItem item){
        repo.add(item);
    }
    public List<MenuItem> searchByName(String name){
        return repo.findAll().stream().filter(i -> i.getName().toLowerCase().contains(name.toLowerCase())).collect(Collectors.toList());
    }
    public List<MenuItem> searchByPrice(double min, double max){
        return repo.findAll().stream().filter(i -> i.getPrice() >= min && i.getPrice() <= max).collect(Collectors.toList());

    }
    public List<MenuItem> getAll(){
        return repo.findAll();
    }

}