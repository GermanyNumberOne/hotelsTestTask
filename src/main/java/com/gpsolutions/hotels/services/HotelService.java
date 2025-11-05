package com.gpsolutions.hotels.services;

import com.gpsolutions.hotels.dao.AmenityRepository;
import com.gpsolutions.hotels.dao.HotelRepository;
import com.gpsolutions.hotels.dto.ArrivalTimeDto;
import com.gpsolutions.hotels.dto.ExtendedHotelInformationDto;
import com.gpsolutions.hotels.dto.ShortHotelInformationDto;
import com.gpsolutions.hotels.exception.InvalidInputDataException;
import com.gpsolutions.hotels.exception.NoParametersSpecifiedException;
import com.gpsolutions.hotels.model.Amenity;
import com.gpsolutions.hotels.model.Hotel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelService {
    private final AmenityRepository amenityRepository;
    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public ShortHotelInformationDto save(ExtendedHotelInformationDto dto){
        Hotel hotel = modelMapper.map(dto, Hotel.class);
        hotel.setId(null);
        hotel.getAddress().setId(null);
        hotel.getContacts().setId(null);
        hotel.getAddress().setHotel(hotel);
        hotel.getContacts().setHotel(hotel);

        if(dto.getAmenities() != null){
            hotel.setAmenities(dto.getAmenities().stream().map(s -> {
                Amenity amenity = amenityRepository.findByName(s);
                if(amenity == null){
                    amenity = new Amenity();
                    amenity.setName(s);
                }
                return amenity;
            }).toList());
        }

        hotelRepository.save(hotel);

        return modelMapper.map(hotel, ShortHotelInformationDto.class);
    }

    public List<ShortHotelInformationDto> getAll(){
        return hotelRepository.findAll().stream().map(hotel -> modelMapper.map(hotel, ShortHotelInformationDto.class)).toList();
    }

    public ExtendedHotelInformationDto getHotelById(Long id){
        Hotel hotel = hotelRepository.findById(id).orElseThrow(() -> new InvalidInputDataException("There's no entity with such id"));

        ExtendedHotelInformationDto dto = modelMapper.map(hotel, ExtendedHotelInformationDto.class);

        List<String> amenitiesNames = new ArrayList<>();
        List<Amenity> amenities = hotel.getAmenities();
        amenities.forEach(amenity -> amenitiesNames.add(amenity.getName()));
        dto.setAmenities(amenitiesNames);

        return dto;
    }

    public List<ShortHotelInformationDto> getAllByFields(Map<String, String> params){
        if(params == null || params.size() == 0)throw new NoParametersSpecifiedException("No parameters specified");
        List<Hotel> hotels = hotelRepository.findAll();

        for (Map.Entry<String, String> entry : params.entrySet()){
            switch (entry.getKey()) {
                case "name" -> hotels = hotels.stream()
                        .filter(hotel -> hotel.getName().toLowerCase(Locale.ROOT).equals(entry.getValue().toLowerCase(Locale.ROOT)))
                        .collect(Collectors.toList());
                case "brand" -> hotels = hotels.stream()
                        .filter(hotel -> hotel.getBrand().toLowerCase(Locale.ROOT).equals(entry.getValue().toLowerCase(Locale.ROOT)))
                        .collect(Collectors.toList());
                case "city" -> hotels = hotels.stream()
                        .filter(hotel -> hotel.getAddress().getCity().toLowerCase(Locale.ROOT).equals(entry.getValue().toLowerCase(Locale.ROOT)))
                        .collect(Collectors.toList());
                case "country" -> hotels = hotels.stream()
                        .filter(hotel -> hotel.getAddress().getCountry().toLowerCase(Locale.ROOT).equals(entry.getValue().toLowerCase(Locale.ROOT)))
                        .collect(Collectors.toList());
                case "amenities" -> hotels = hotels.stream()
                        .filter(hotel -> hotel.getAmenities().stream()
                        .filter(amenity -> amenity.getName().toLowerCase(Locale.ROOT).equals(entry.getValue().toLowerCase(Locale.ROOT)))
                                .toList().size() > 0).collect(Collectors.toList());
            }
        }

        return hotels.stream().map(hotel -> modelMapper.map(hotel, ShortHotelInformationDto.class)).toList();
    }

    @Transactional
    public void addAmenitiesToHotel(Long id, String[] amenities){
        Hotel hotel = hotelRepository.findById(id).orElseThrow(() -> new InvalidInputDataException("Invalid hotel id"));
        List<Amenity> amenityList = hotel.getAmenities();
        if(amenityList == null)amenityList = new ArrayList<>();

        for (String amenity : amenities){
            if(amenityRepository.findByName(amenity) != null)continue;
            Amenity temp = new Amenity();
            temp.setName(amenity);
            amenityRepository.save(temp);
            amenityList.add(temp);
        }

        hotel.setAmenities(amenityList);
    }

    public Map<String, Integer> getHistogram(String param){
        List<Hotel> hotels = hotelRepository.findAll();
        Map<String, Integer> map = new HashMap<>();

        for (Hotel h : hotels){
            switch (param) {
                case "brand" -> {
                    if(map.containsKey(h.getBrand()))map.put(h.getBrand(), map.get(h.getBrand()) + 1);
                    else map.put(h.getBrand(), 1);
                }
                case "city" -> {
                    if(map.containsKey(h.getAddress().getCity()))map.put(h.getAddress().getCity(), map.get(h.getAddress().getCity()) + 1);
                    else map.put(h.getAddress().getCity(), 1);
                }
                case "country" -> {
                    if(map.containsKey(h.getAddress().getCountry()))map.put(h.getAddress().getCountry(), map.get(h.getAddress().getCountry()) + 1);
                    else map.put(h.getAddress().getCountry(), 1);
                }
                case "amenities" -> h.getAmenities().forEach(amenity -> {
                    if(map.containsKey(amenity.getName()))map.put(amenity.getName(), map.get(amenity.getName()) + 1);
                    else map.put(amenity.getName(), 1);
                });
            }
        }

        return map;
    }
}
