package emsi.iir.historyservice.service;

import emsi.iir.historyservice.model.WeatherHistory;
import emsi.iir.historyservice.repository.WeatherHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoryService {

    private final WeatherHistoryRepository repository;

    public HistoryService(WeatherHistoryRepository repository) {
        this.repository = repository;
    }

    public WeatherHistory save(WeatherHistory history) {
        return repository.save(history);
    }

    public List<WeatherHistory> getByCity(String city) {
        return repository.findByCity(city);
    }

    public List<WeatherHistory> getAll() {
        return repository.findAll();
    }
}
