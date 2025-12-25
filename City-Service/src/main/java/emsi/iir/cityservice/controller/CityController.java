package emsi.iir.cityservice.controller;

import emsi.iir.cityservice.model.City;
import emsi.iir.cityservice.service.CityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")
@RestController
@RequestMapping("/cities")
public class CityController {

    private final CityService cityService;
    private static final List<String> MOROCCO_CITIES = List.of(
            "Casablanca", "Rabat", "Marrakech", "Agadir",
            "Fes", "Tangier", "Meknes", "Oujda", "Temara", "Sale"
    );

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @GetMapping
    public List<String> getCities() {
        return MOROCCO_CITIES;
    }

    @PostMapping
    public City addCity(@RequestBody City city) {
        return cityService.addCity(city);
    }

    @DeleteMapping("/{id}")
    public void deleteCity(@PathVariable Long id) {
        cityService.deleteCity(id);
    }
}
