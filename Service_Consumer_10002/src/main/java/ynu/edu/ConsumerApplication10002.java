package ynu.edu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import ynu.edu.rule.RandomLoadBalance;

@SpringBootApplication
@EnableFeignClients
@LoadBalancerClient(name = "provider1-service", configuration = RandomLoadBalance.class)
public class ConsumerApplication10002 {

    public static void main(String[] args) {
        SpringApplication.run(ConsumerApplication10002.class, args);
    }
}
