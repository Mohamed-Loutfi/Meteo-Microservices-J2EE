package emsi.iir.historyservice.repository;

import emsi.iir.historyservice.model.WeatherHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WeatherHistoryRepository extends JpaRepository<WeatherHistory, Long> {
    List<WeatherHistory> findByCity(String city);
}
