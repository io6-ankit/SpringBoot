package country.example.countryName.controller;

import country.example.countryName.model.Country;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("countries")
@CrossOrigin
public class CountryController {
    List<Country> countries = new ArrayList<>();

    // Constructor (initial data)
    public CountryController() {
        countries.add(new Country("India", "New Delhi"));
        countries.add(new Country("USA", "Washington DC"));
    }

    // 🔹 GET all
    @GetMapping
    public List<Country> getAllCountries() {
        return countries;
    }

    // 🔹 GET by name
    @GetMapping("/{name}")
    public Country getCountry(@PathVariable String name) {
        return countries.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    // 🔹 POST (add new)
    @PostMapping
    public String addCountry(@RequestBody Country country) {
        countries.add(country);
        return "Country added";
    }

    // 🔹 PUT (update)
    @PutMapping("/{name}")
    public String updateCountry(@PathVariable String name, @RequestBody Country updatedCountry) {
        for (Country c : countries) {
            if (c.getName().equalsIgnoreCase(name)) {
                c.setCapital(updatedCountry.getCapital());
                c.setImageUrl(updatedCountry.getImageUrl());
                return "Updated";
            }
        }
        return "Not found";
    }

    // 🔹 DELETE
    @DeleteMapping("/{name}")
    public String deleteCountry(@PathVariable String name) {
        countries.removeIf(c -> c.getName().equalsIgnoreCase(name));
        return "Deleted";
    }
}
