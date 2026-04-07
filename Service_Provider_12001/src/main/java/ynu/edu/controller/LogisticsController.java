package ynu.edu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import ynu.edu.entity.Logistics;

@RestController
@RequestMapping("/logistics")
public class LogisticsController {
//快递派送服务
    @GetMapping("/getLogistics/{packageId}")
    public Logistics getLogistics(@PathVariable("packageId") String packageId) {
        Logistics logistics = new Logistics();
        logistics.setPackageId(packageId);
        logistics.setStatus("已揽收，派送中");
        logistics.setExpectTime("明日18:00前送达");
        return logistics;
    }
}