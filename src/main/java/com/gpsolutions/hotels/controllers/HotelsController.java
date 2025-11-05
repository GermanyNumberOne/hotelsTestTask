package com.gpsolutions.hotels.controllers;

import com.gpsolutions.hotels.dto.ExtendedHotelInformationDto;
import com.gpsolutions.hotels.dto.ShortHotelInformationDto;
import com.gpsolutions.hotels.services.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
@RequiredArgsConstructor
public class HotelsController {
    private final HotelService hotelService;

    @Operation(
            summary = "Getting all hotels",
            description = "Returning all hotels as short info instance"
    )
    @GetMapping("/hotels")
    public List<ShortHotelInformationDto> getAll(){
        return hotelService.getAll();
    }

    @Operation(
            summary = "Get specified hotel",
            description = "Returning specified hotel (by it's id) as extended info instance"
    )
    @GetMapping("/hotels/{id}")
    public ExtendedHotelInformationDto getHotelById(@PathVariable Long id){
        return hotelService.getHotelById(id);
    }

    @Operation(
            summary = "Get all hotels by specified parameter",
            description = "Returning all hotels by specified parameter (field name = value)." +
                    "Supported fields: name, brand, city, country, amenities"
    )
    @GetMapping("/search")
    public List<ShortHotelInformationDto> getAllByField(@RequestParam Map<String, String> params){
        return hotelService.getAllByFields(params);
    }


    @Operation(
            summary = "Save new hotel or update old",
            description = "Accepting extended hotel's dto instance"
    )
    @PostMapping("/hotels")
    public ShortHotelInformationDto saveHotel(@RequestBody ExtendedHotelInformationDto hotel){
        return hotelService.save(hotel);
    }

    @Operation(
            summary = "Add amenities to hotel",
            description = "Accepting array of strings"
    )
    @PostMapping("/hotels/{id}/amenities")
    public void addHotelAmenities(@PathVariable Long id, @RequestBody String[] amenityDtos){
        hotelService.addAmenitiesToHotel(id, amenityDtos);
    }

    @Operation(
            summary = "Get amount of hotels grouped by each value of specified parameter",
            description = "Supported parameters: brand, city, country, amenities"
    )
    @GetMapping("/histogram/{param}")
    public Map<String, Integer> getHistogramByField(@PathVariable String param){
        return hotelService.getHistogram(param);
    }
}
