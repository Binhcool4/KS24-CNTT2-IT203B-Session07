package Cau5.OrderRepositoryImpl;
import Cau5.OrderRepository;
import Cau5.model.Order;
import java.util.*;

public class DatabaseOrderRepository implements OrderRepository {
    private List<Order> database = new ArrayList<>();
    @Override public void save(Order order) { database.add(order); }
    @Override public List<Order> findAll() { return database; }
}