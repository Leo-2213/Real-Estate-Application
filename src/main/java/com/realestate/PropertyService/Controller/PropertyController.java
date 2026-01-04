package com.realestate.PropertyService.Controller;

import com.realestate.PropertyService.Entities.Property;
import com.realestate.PropertyService.Repository.PropertyRepository;
import com.realestate.PropertyService.Services.PropertyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }


    @GetMapping()
    public ResponseEntity<List<Property>> getAllProperties() {
        List<Property> allProperties = propertyService.getAll();
        return new ResponseEntity<>(allProperties, HttpStatus.OK);
    }
}
