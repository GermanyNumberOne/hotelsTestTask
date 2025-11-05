package com.gpsolutions.hotels.config;

import com.gpsolutions.hotels.dto.*;
import com.gpsolutions.hotels.model.Address;
import com.gpsolutions.hotels.model.Amenity;
import com.gpsolutions.hotels.model.Contacts;
import com.gpsolutions.hotels.model.Hotel;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration
public class AppConfig {
    @Bean
    public ModelMapper modelMapperBean(){
        ModelMapper modelMapper = new ModelMapper();

        PropertyMap<Hotel, ShortHotelInformationDto> hotelToShortInfoMap = new PropertyMap<>() {
            @Override
            protected void configure() {
                map().setId(source.getId());
                map().setPhone(source.getContacts().getPhone());
                map().setAddress(source.getAddress().toString());
                map().setDescription(source.getDescription());
                map().setName(source.getName());
            }
        };



        PropertyMap<Hotel, ExtendedHotelInformationDto> hotelToExtendedInfoMap = new PropertyMap<>() {
            @Override
            protected void configure() {
                map().setId(source.getId());
                map().setName(source.getName());
                map().setBrand(source.getBrand());
                map().setDescription(source.getDescription());

                map().setAddress(new AddressDto());
                map().getAddress().setCity(source.getAddress().getCity());
                map().getAddress().setStreet(source.getAddress().getStreet());
                map().getAddress().setCountry(source.getAddress().getCountry());
                map().getAddress().setHouseNumber(source.getAddress().getHouseNumber());
                map().getAddress().setPostCode(source.getAddress().getPostCode());

                map().setContacts(new ContactsDto());
                map().getContacts().setPhone(source.getContacts().getPhone());
                map().getContacts().setEmail(source.getContacts().getEmail());


                map().setArrivalTime(new ArrivalTimeDto());
                map().getArrivalTime().setCheckIn(source.getCheckIn());
                map().getArrivalTime().setCheckOut(source.getCheckOut());

                map().setAmenities(new ArrayList<>());
                if (source.getAmenities() != null) {
                    map().setAmenities(source.getAmenities().stream().map(Amenity::getName).toList());
                }
            }
        };

        PropertyMap<ExtendedHotelInformationDto, Hotel> extendedInfoToHotelMap = new PropertyMap<>() {
            @Override
            protected void configure() {
                map().setId(source.getId());
                map().setName(source.getName());
                map().setBrand(source.getBrand());
                map().setDescription(source.getDescription());

                map().setAddress(new Address());
                map().getAddress().setCity(source.getAddress().getCity());
                map().getAddress().setStreet(source.getAddress().getStreet());
                map().getAddress().setCountry(source.getAddress().getCountry());
                map().getAddress().setHouseNumber(source.getAddress().getHouseNumber());
                map().getAddress().setPostCode(source.getAddress().getPostCode());

                map().setContacts(new Contacts());
                map().getContacts().setPhone(source.getContacts().getPhone());
                map().getContacts().setEmail(source.getContacts().getEmail());


                map().setCheckIn(source.getArrivalTime().getCheckIn());
                map().setCheckOut(source.getArrivalTime().getCheckOut());

                map().setAmenities(new ArrayList<>());
                if (source.getAmenities() != null) {
                    map().setAmenities(source.getAmenities().stream().map(this::amenityNameToAmenity).toList());
                }
            }

            private Amenity amenityNameToAmenity(String name){
                Amenity amenity = new Amenity();
                amenity.setName(name);
                return amenity;
            }
        };

        modelMapper.addMappings(extendedInfoToHotelMap);
        modelMapper.addMappings(hotelToShortInfoMap);
        modelMapper.addMappings(hotelToExtendedInfoMap);

        return modelMapper;
    }
}
