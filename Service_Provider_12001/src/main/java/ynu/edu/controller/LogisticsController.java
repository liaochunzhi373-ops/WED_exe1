package ynu.edu.controller;

import org.springframework.web.bind.annotation.*;
import ynu.edu.entity.Logistics;

@RestController
@RequestMapping("/logistics")
public class LogisticsController {
//快递派送服务
    @GetMapping("/getLogistics/{packageId}")
    public Logistics getLogistics(@PathVariable("packageId") String packageId) {
        if (packageId.startsWith("slow")) {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        Logistics logistics = new Logistics();
        logistics.setPackageId(packageId);
        logistics.setStatus("已揽收，派送中");
        logistics.setExpectTime("明日18:00前送达");
        return logistics;
    }
    // 2. POST 创建
    @PostMapping("/create")
    public String createLogistics(@RequestBody Logistics logistics) {
        return "POST 创建物流成功：包裹号=" + logistics.getPackageId();
    }

    // 3. PUT 修改
    @PutMapping("/update/{packageId}")
    public String updateLogistics(@PathVariable ("packageId") String packageId, @RequestBody Logistics logistics) {
        logistics.setPackageId(packageId);
        return "PUT 修改物流成功：包裹号=" + packageId;
    }

    // 4. DELETE 删除
    @DeleteMapping("/delete/{packageId}")
    public String deleteLogistics(@PathVariable ("packageId") String packageId) {
        return "DELETE 删除物流成功：包裹号=" + packageId;
    }
}