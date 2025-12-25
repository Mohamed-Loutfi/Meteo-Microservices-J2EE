package emsi.iir.historyservice.controller;

import emsi.iir.historyservice.model.WeatherHistory;
import emsi.iir.historyservice.service.HistoryService;
import org.springframework.web.bind.annotation.*;
import emsi.iir.weatherservice.model.WeatherDTO;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/history")
@CrossOrigin(origins = "*")
public class HistoryController {

    private final HistoryService service;

    public HistoryController(HistoryService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public WeatherHistory addHistory(@RequestBody WeatherDTO dto) {
        WeatherHistory history = new WeatherHistory(
                dto.getCity(),
                dto.getTemperature(),
                dto.getCondition(),
                dto.getDate()
        );
        return service.save(history);
    }

    @GetMapping("/{city}")
    public List<WeatherHistory> getHistoryByCity(@PathVariable String city) {
        return service.getByCity(city);
    }

    @GetMapping("/all")
    public List<WeatherHistory> getAllHistory() {
        return service.getAll();
    }
    @GetMapping("/graph/{city}")
    public Map<String, Object> getHistoryForGraph(@PathVariable String city) {
        List<WeatherHistory> history = service.getByCity(city);
        List<String> dates = history.stream()
                .map(h -> h.getDate().toString())
                .toList();
        List<Double> temps = history.stream()
                .map(WeatherHistory::getTemperature)
                .toList();

        return Map.of(
                "dates", dates,
                "temperatures", temps
        );
    }
}
