package com.realestate.PropertyService.Services;

import com.realestate.PropertyService.Entities.Property;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PropertyService {
    public List<Property> getAll();
}
