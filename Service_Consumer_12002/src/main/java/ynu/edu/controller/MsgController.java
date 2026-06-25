package ynu.edu.controller;

import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import jakarta.annotation.Resource;
import org.springframework.cloud.client.ServiceInstance;
import ynu.edu.entity.Logistics;
import ynu.edu.entity.Message;
import ynu.edu.feign.LogisticsService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/msg")
public class MsgController {
    // 统一获取服务地址
    @Resource
    private LogisticsService logisticsService;

    private final AtomicInteger successCount = new AtomicInteger(0);
    private final AtomicInteger failCount = new AtomicInteger(0);
    private final AtomicInteger slowCount = new AtomicInteger(0);
    // 1. GET 查询
    @GetMapping("/sendMsg/{packageId}")
    @CircuitBreaker(name = "breakB", fallbackMethod = "sendMsgDown")
    public Message sendMsg(@PathVariable("packageId") String packageId) {
        long startTime = System.currentTimeMillis();
        Logistics logistics = logisticsService.getLogistics(packageId);
        long duration = System.currentTimeMillis() - startTime;
        
        Message message = new Message();
        message.setPackageId(logistics.getPackageId());
        message.setStatus(logistics.getStatus());
        message.setMsg("您的包裹已发出，预计" + logistics.getExpectTime() + "送达");
        message.setSendStatus("短信发送成功");
        
        int s = successCount.incrementAndGet();
        int f = failCount.get();
        int sl = slowCount.get();
        
        if (duration > 2000) {
            sl = slowCount.incrementAndGet();
            System.out.println("【breakB】慢调用 | 总请求:" + (s + f) + " 成功:" + s + " 慢调用:" + sl + " 慢调用率:" + (sl * 100 / (s + f)) + "% | 耗时:" + duration + "ms");
        } else {
            System.out.println("【breakB】成功 | 总请求:" + (s + f) + " 成功:" + s + " 失败:" + f + " 当前失败率:" + (f * 100 / (s + f)) + "% | 耗时:" + duration + "ms");
        }
        return message;
    }

    // 2. POST 调用
    @PostMapping("/create")
    public String create(@RequestBody Logistics logistics) {
        return logisticsService.createLogistics(logistics);
    }

    // 3. PUT 调用
    @PutMapping("/update/{packageId}")
    public String update(@PathVariable ("packageId") String packageId, @RequestBody Logistics logistics) {
        return logisticsService.updateLogistics(packageId, logistics);
    }

    // 4. DELETE 调用
    @DeleteMapping("/delete/{packageId}")
    public String delete(@PathVariable ("packageId") String packageId) {
        return logisticsService.deleteLogistics(packageId);
    }

    public Message sendMsgDown(String packageId, Exception e) {
        int f = failCount.incrementAndGet();
        int s = successCount.get();
        System.out.println("【breakB】失败 | 总请求:" + (s + f) + " 成功:" + s + " 失败:" + f +
                " 当前失败率:" + (f * 100 / (s + f)) + "% | 异常:" + e.getClass().getSimpleName());
        Message msg = new Message();
        msg.setPackageId(packageId);
        msg.setStatus("未知");
        msg.setMsg("物流查询失败，请稍后重试");
        msg.setSendStatus("短信发送失败-降级");
        return msg;
    }
}