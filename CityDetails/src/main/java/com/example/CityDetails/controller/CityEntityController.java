package com.example.CityDetails.controller;

import com.example.CityDetails.Entity.CityEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/city")
public class CityEntityController {
    private Map<Long, CityEntity> CityEntites= new HashMap<>();
    @GetMapping
    public List<CityEntity> getAll(){
        return new ArrayList<>(CityEntites.values());
    }
    @PostMapping
    public boolean createEntity(@RequestBody CityEntity myEntity){
        CityEntites.put(myEntity.getId(), myEntity);
        return true;
    }
}
