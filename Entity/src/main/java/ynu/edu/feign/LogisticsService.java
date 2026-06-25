package ynu.edu.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import ynu.edu.entity.Logistics;

@FeignClient("provider2-service")
public interface LogisticsService {
    @GetMapping("/logistics/getLogistics/{packageId}")
    Logistics getLogistics(@PathVariable("packageId") String packageId);

    @PostMapping("/logistics/create")
    String createLogistics(@RequestBody Logistics logistics);

    @PutMapping("/logistics/update/{packageId}")
    String updateLogistics(@PathVariable("packageId") String packageId, @RequestBody Logistics logistics);

    @DeleteMapping("/logistics/delete/{packageId}")
    String deleteLogistics(@PathVariable("packageId") String packageId);
}
