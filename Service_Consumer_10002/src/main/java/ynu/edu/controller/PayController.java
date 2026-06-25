package ynu.edu.controller;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import ynu.edu.entity.Order;
import ynu.edu.entity.Pay;
import ynu.edu.feign.OrderService;

import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/pay")
public class PayController {
    @Resource
    private OrderService orderService;

    private final AtomicInteger successCount = new AtomicInteger(0);
    private final AtomicInteger failCount = new AtomicInteger(0);

    @GetMapping("/getPayById/{orderId}")
    @RateLimiter(name = "rateA", fallbackMethod = "rateLimiterDown")
    public Pay getPayById(@PathVariable("orderId") Integer orderId) {
        System.out.println("【rateA】收到请求 | orderId:" + orderId + " | 线程:" + Thread.currentThread().getName());
        Order order = orderService.getOrderById(orderId);
        Pay pay = new Pay();
        pay.setOrderId(order.getOrderId());
        pay.setGoodsName(order.getGoodsName());
        pay.setPrice(order.getPrice());
        pay.setPayStatus("支付成功");
        int s = successCount.incrementAndGet();
        int f = failCount.get();
        System.out.println("【rateA】成功 | 总请求:" + (s + f) + " 成功:" + s + " 失败:" + f + " 当前失败率:" + (f * 100 / (s + f)) + "% | orderId:" + orderId);
        return pay;
    }

    public Pay rateLimiterDown(Integer orderId, Exception e) {
        int f = failCount.incrementAndGet();
        int s = successCount.get();
        System.out.println("【rateA】降级 | 总请求:" + (s + f) + " 成功:" + s + " 失败:" + f + " 当前失败率:" +
                (f * 100 / (s + f)) + "% | orderId:" + orderId + " 原因:" + e.getClass().getSimpleName());
        Pay pay = new Pay();
        pay.setOrderId(orderId);
        pay.setPayStatus("支付失败-限流器降级");
        return pay;
    }
}
