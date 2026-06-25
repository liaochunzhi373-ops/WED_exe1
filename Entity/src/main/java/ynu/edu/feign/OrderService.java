package ynu.edu.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import ynu.edu.entity.Order;

@FeignClient("provider1-service")
public interface OrderService {
    @GetMapping("/order/getOrderById/{orderId}")
    Order getOrderById(@PathVariable ("orderId") Integer orderId);

    @PostMapping("/order/create")
    String createOrder(@RequestBody Order order);

    @PutMapping("/order/update/{orderId}")
    String updateOrder(@PathVariable ("orderId") Integer orderId, @RequestBody Order order);

    @DeleteMapping("/order/delete/{orderId}")
    String deleteOrder(@PathVariable ("orderId") Integer orderId);
}
