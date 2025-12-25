package emsi.iir.weatherservice.scheduler;

import emsi.iir.alertservice.dto.AlertDTO;
import emsi.iir.weatherservice.client.AlertClient;
import emsi.iir.weatherservice.client.CityClient;
import emsi.iir.weatherservice.client.HistoryClient;
import emsi.iir.weatherservice.model.WeatherDTO;
import emsi.iir.weatherservice.service.WeatherService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Component
public class WeatherScheduler {

    private final WeatherService weatherService;
    private final CityClient cityClient;
    private final HistoryClient historyClient;
    private final AlertClient alertClient;
    public WeatherScheduler(WeatherService weatherService,CityClient cityClient,HistoryClient historyClient,AlertClient alertClient) {
        this.weatherService = weatherService;
        this.cityClient = cityClient;
        this.historyClient = historyClient;
        this.alertClient = alertClient;
    }

    @Scheduled(cron = "0 0 * * * *")
    public void savePeriodicWeather() {

        List<String> cities = cityClient.getAllCities(); // ✅ appel CityService

        for (String city : cities) {

            Map<String, Object> data = weatherService.getWeather(city);

            Map<String,Object> main = (Map<String,Object>) data.get("main");
            Double temp = Double.parseDouble(main.get("temp").toString());

            List<Map<String,Object>> weatherList = (List<Map<String,Object>>) data.get("weather");
            String condition = weatherList.get(0).get("main").toString();

            WeatherDTO dto = new WeatherDTO(
                    city,
                    temp,
                    condition,
                    LocalDateTime.now()
            );

            historyClient.saveHistory(dto);

            AlertDTO alertDTO = new AlertDTO();
            alertDTO.setCity(city);
            if(temp >= 40){
                alertDTO.setType("Canicule");
                alertDTO.setMessage("Température très élevée !");
            } else if(temp <= 5){
                alertDTO.setType("Froid");
                alertDTO.setMessage("Température très basse !");
            } else if(condition.equalsIgnoreCase("Rain")){
                alertDTO.setType("Pluie");
                alertDTO.setMessage("Risque de fortes pluies !");
            }
            if(alertDTO.getType() != null) {
                alertClient.checkAlert(alertDTO);
        }

        System.out.println("Weather saved for all cities");
    }
}}
