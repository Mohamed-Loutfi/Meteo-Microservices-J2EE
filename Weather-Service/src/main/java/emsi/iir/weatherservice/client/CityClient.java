package emsi.iir.weatherservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "city-service", url = "http://localhost:8081")
public interface CityClient {
    @GetMapping("/cities")
    List<String> getAllCities();
}
