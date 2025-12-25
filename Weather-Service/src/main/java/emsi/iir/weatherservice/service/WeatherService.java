package emsi.iir.weatherservice.service;

import emsi.iir.weatherservice.client.HistoryClient;
import emsi.iir.weatherservice.client.WeatherFeignClient;
import emsi.iir.weatherservice.model.WeatherDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class WeatherService {

    private final WeatherFeignClient feignClient;
    private final HistoryClient historyClient;

    @Value("${weather.api.key}")
    private String apiKey;

    public WeatherService(WeatherFeignClient feignClient, HistoryClient historyClient) {
        this.feignClient = feignClient;
        this.historyClient = historyClient;
    }

    @CircuitBreaker(name = "weatherCB", fallbackMethod = "fallbackWeather")
    public Map<String, Object> getWeather(String city) {
        return feignClient.getWeather(city, apiKey, "metric");
    }


    public Map<String, Object> fallbackWeather(String city, Throwable ex) {
        return Map.of(
                "city", city,
                "temperature", "N/A",
                "status", "Service indisponible",
                "error", ex.getMessage()
        );
    }
}
