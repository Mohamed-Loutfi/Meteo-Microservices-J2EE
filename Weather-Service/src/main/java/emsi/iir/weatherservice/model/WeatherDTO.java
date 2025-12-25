package emsi.iir.weatherservice.model;

import java.time.LocalDateTime;

public class WeatherDTO {
    private String city;
    private Double temperature;
    private String condition;
    private LocalDateTime date;

    public WeatherDTO() {}

    public WeatherDTO(String city, Double temperature, String condition, LocalDateTime date) {
        this.city = city;
        this.temperature = temperature;
        this.condition = condition;
        this.date = date;
    }
    @Override
    public String toString() {
        return "WeatherDTO{" +
                "city='" + city + '\'' +
                ", temperature=" + temperature +
                ", condition='" + condition + '\'' +
                ", date=" + date +
                '}';
    }

    // getters & setters

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
