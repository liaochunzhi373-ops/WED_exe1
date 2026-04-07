package ynu.edu.controller;

import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.cloud.client.ServiceInstance;
import ynu.edu.entity.Order;
import ynu.edu.entity.Pay;

import java.util.List;

@RestController
@RequestMapping("/pay")
public class PayController {

    @Resource
    private RestTemplate restTemplate;

    // 注入服务发现客户端（从Eureka获取服务）
    @Resource
    private DiscoveryClient discoveryClient;

    @GetMapping("/getPayById/{orderId}")
    public Pay getPayById(@PathVariable("orderId") Integer orderId) {
        // 从注册中心获取服务
        List<ServiceInstance> instances = discoveryClient.getInstances("provider-10001");
        ServiceInstance instance = instances.get(0);

        // 动态拼接地址
        String url = "http://"+instance.getHost()+":"+instance.getPort()+"/order/getOrderById/"+orderId;
        Order order = restTemplate.getForObject(url, Order.class);

        Pay pay = new Pay();
        pay.setOrderId(order.getOrderId());
        pay.setGoodsName(order.getGoodsName());
        pay.setPrice(order.getPrice());
        pay.setPayStatus("支付成功");
        return pay;
    }
}