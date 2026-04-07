package ynu.edu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import ynu.edu.entity.Order;

//     外卖订单服务：创建订单
@RestController
@RequestMapping("/order")
public class OrderController {
    @GetMapping("/getOrderById/{orderId}")
    public Order getOrderById(@PathVariable("orderId") Integer orderId) {
        Order order = new Order();
        order.setOrderId(orderId);
        order.setGoodsName("黄焖鸡米饭");
        order.setPrice(28.0);
        return order;
    }
}