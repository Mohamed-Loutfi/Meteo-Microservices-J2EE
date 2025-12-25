package emsi.iir.alertservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@FeignClient(name = "weather-service", fallback = WeatherClientFallback.class)
public interface WeatherClient {

    @GetMapping("/weather")
    Map<String, Object> getWeather(@RequestParam String city);
}
