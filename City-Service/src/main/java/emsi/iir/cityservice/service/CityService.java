package emsi.iir.cityservice.service;

import emsi.iir.cityservice.model.City;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CityService {

    private final List<City> cities = new ArrayList<>();
    private Long idCounter = 1L;

    public List<City> getAllCities() {
        return cities;
    }

    public City addCity(City city) {
        city.setId(idCounter++);
        cities.add(city);
        return city;
    }

    public void deleteCity(Long id) {
        cities.removeIf(city -> city.getId().equals(id));
    }
}
