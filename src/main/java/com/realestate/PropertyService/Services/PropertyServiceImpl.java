package com.realestate.PropertyService.Services;

import com.realestate.PropertyService.Entities.Property;
import com.realestate.PropertyService.Repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyServiceImpl implements PropertyService{

    private final PropertyRepository propertyRepository;

    public PropertyServiceImpl(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    @Override
    public List<Property> getAll() {
        return propertyRepository.getAllProperties();
    }
}
