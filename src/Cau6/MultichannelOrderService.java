package Cau6;

import Cau5.model.Order;
import Cau5.OrderService;

public class MultichannelOrderService {
    private OrderService coreService;

    public void processOrderWithChannel(Order order, SalesChannelFactory factory) {
        System.out.println(">>> ĐANG XỬ LÝ TRÊN KÊNH: " + factory.getChannelName().toUpperCase());

        var discount = factory.createDiscount();
        var payment = factory.createPayment();
        var notify = factory.createNotification();

        coreService = new OrderService(new Cau5.OrderRepositoryImpl.DatabaseOrderRepository(), notify);
        coreService.placeOrder(order, discount, payment);
    }
}
