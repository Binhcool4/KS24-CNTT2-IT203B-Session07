package Cau5.OrderRepositoryImpl;

import Cau5.OrderRepository;
import Cau5.model.Order;

import java.util.ArrayList;
import java.util.List;

public class FileOrderRepository implements OrderRepository {
    private List<Order> file = new ArrayList<>();
    @Override public void save(Order order) { file.add(order); }
    @Override public List<Order> findAll() { return file; }
}
