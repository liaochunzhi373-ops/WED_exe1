package ynu.edu.controller;

import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.cloud.client.ServiceInstance;
import ynu.edu.entity.Logistics;
import ynu.edu.entity.Message;

import java.util.List;

@RestController
@RequestMapping("/msg")
public class MsgController {

    @Resource
    private RestTemplate restTemplate;

    // 注入服务发现
    @Resource
    private DiscoveryClient discoveryClient;

    @GetMapping("/sendMsg/{packageId}")
    public Message sendMsg(@PathVariable("packageId") String packageId) {
        // 从Eureka获取物流服务
        List<ServiceInstance> instances = discoveryClient.getInstances("provider-12001");
        ServiceInstance instance = instances.get(0);
        String url = "http://"+instance.getHost()+":"+instance.getPort()+"/logistics/getLogistics/"+packageId;
        Logistics logistics = restTemplate.getForObject(url, Logistics.class);

        Message message = new Message();
        message.setPackageId(logistics.getPackageId());
        message.setStatus(logistics.getStatus());
        message.setMsg("您的包裹已发出，预计"+logistics.getExpectTime()+"送达");
        message.setSendStatus("短信发送成功");
        return message;
    }
}