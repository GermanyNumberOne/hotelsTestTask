package com.gpsolutions.hotels.services;

import com.gpsolutions.hotels.dao.AmenityRepository;
import com.gpsolutions.hotels.dto.AmenityDto;
import com.gpsolutions.hotels.exception.InvalidInputDataException;
import com.gpsolutions.hotels.model.Amenity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AmenitiesService {
    private final AmenityRepository amenityRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public AmenityDto save(AmenityDto dto){
        return modelMapper.map(amenityRepository.save(modelMapper.map(dto, Amenity.class)), AmenityDto.class);
    }

    public AmenityDto findById(Long id){
        return modelMapper.map(amenityRepository.findById(id)
                .orElseThrow(() -> new InvalidInputDataException("There's no amenity with such id")), AmenityDto.class);
    }

    @Transactional
    public void deleteById(Long id){
        amenityRepository.deleteById(id);
    }

    public AmenityDto findByName(String string){
        return modelMapper.map(amenityRepository.findByName(string), AmenityDto.class);
    }
}
