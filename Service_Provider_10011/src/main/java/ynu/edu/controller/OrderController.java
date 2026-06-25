package ynu.edu.controller;

import org.springframework.web.bind.annotation.*;
import ynu.edu.entity.Order;

//     外卖订单服务：创建订单
@RestController
@RequestMapping("/order")
public class OrderController {
    @GetMapping("/getOrderById/{orderId}")
    public Order getOrderById(@PathVariable("orderId") Integer orderId) {
        Order order = new Order();
        order.setOrderId(orderId);
        order.setGoodsName("黄焖鸡米饭from10011");
        order.setPrice(28.0);
        return order;
    }
    // 2. POST 新增
    @PostMapping("/create")
    public String createOrder(@RequestBody Order order) {
        return "POST 创建成功：" + order.getGoodsName() + "，价格：" + order.getPrice();
    }

    // 3. PUT 修改
    @PutMapping("/update/{orderId}")
    public String updateOrder(@PathVariable("orderId") Integer orderId, @RequestBody Order order) {
        order.setOrderId(orderId);
        return "PUT 修改成功：订单ID=" + orderId;
    }
    // 4. DELETE 删除
    @DeleteMapping("/delete/{orderId}")
    public String deleteOrder(@PathVariable("orderId") Integer orderId) {
        return "DELETE 删除成功：订单ID=" + orderId;
    }
}
