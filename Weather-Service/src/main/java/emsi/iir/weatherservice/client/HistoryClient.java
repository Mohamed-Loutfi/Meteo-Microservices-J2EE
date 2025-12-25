package emsi.iir.weatherservice.client;

import emsi.iir.weatherservice.model.WeatherDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "history-service", url = "http://localhost:8084")
public interface HistoryClient {

    @PostMapping("/history/add")
    WeatherDTO saveHistory(WeatherDTO weather);
}
