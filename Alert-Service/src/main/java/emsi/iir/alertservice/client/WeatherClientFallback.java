package emsi.iir.alertservice.client;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class WeatherClientFallback implements WeatherClient {

    @Override
    public Map<String, Object> getWeather(String city) {
        Map<String, Object> fallback = new HashMap<>();
        fallback.put("city", city);
        fallback.put("temperature", "unknown");
        fallback.put("status", "Weather Service unavailable");
        return fallback;
    }
}
