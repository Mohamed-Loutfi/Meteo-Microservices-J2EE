package emsi.iir.weatherservice.client;

import emsi.iir.alertservice.dto.AlertDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "alert-service", url = "http://localhost:8083")
public interface AlertClient {
    @PostMapping("/alerts/check")
    void checkAlert(@RequestBody AlertDTO alert);
}
