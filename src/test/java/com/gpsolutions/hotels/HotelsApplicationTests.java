package com.gpsolutions.hotels;

import com.gpsolutions.hotels.dao.HotelRepository;
import com.gpsolutions.hotels.dto.ArrivalTimeDto;
import com.gpsolutions.hotels.dto.ExtendedHotelInformationDto;
import com.gpsolutions.hotels.dto.ShortHotelInformationDto;
import com.gpsolutions.hotels.model.Address;
import com.gpsolutions.hotels.model.Amenity;
import com.gpsolutions.hotels.model.Contacts;
import com.gpsolutions.hotels.model.Hotel;
import com.gpsolutions.hotels.services.HotelService;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@SpringBootTest
@AutoConfigureMockMvc
class HotelsApplicationTests {
    @MockitoBean
    private HotelRepository hotelRepository;
    @Autowired
    private HotelService hotelService;
    @Autowired
    private ModelMapper modelMapper;

    private List<Hotel> getListHotels(int number){
        List<Hotel> hotels = new ArrayList<>();
        for (int i = 0; i < number; i++){
            hotels.add(getNewFilledHotel());
        }
        return hotels;
    }

    private String getRandomCity(){
        String[] cities = {"Minsk", "Brest", "Gomel", "Mogilev", "Pinsk"};
        return cities[(int) (Math.random()*(cities.length-1))];
    }

    private Hotel getNewFilledHotel(){
        Hotel hotel = new Hotel();
        Address address = new Address();
        address.setCity(getRandomCity());
        address.setCountry("Belarus");
        address.setPostCode(address.getCity().getBytes().toString());
        address.setStreet("Pobedy");
        address.setHouseNumber(123);
        hotel.setAddress(address);
        Contacts contacts = new Contacts();
        contacts.setEmail("some" + "@email.com");
        contacts.setPhone("+375" + "12312");
        hotel.setContacts(contacts);

        hotel.setName(hotel.getAddress().getCity() + " hotel");
        hotel.setBrand("Brand");
        hotel.setCheckIn(LocalTime.of(14, 00));
        hotel.setCheckOut(LocalTime.of(20, 00));
        hotel.setDescription("Description of " + hotel.getName());

        List<Amenity> amenities = new ArrayList<>();

        for (int i = 0; i < 10; i++){
            if((int)Math.random()*11 == 3)break;
            Amenity amenity = new Amenity();
            amenity.setName("amenity" + i);
            amenities.add(amenity);
        }

        hotel.setAmenities(amenities);

        return hotel;
    }

    private ExtendedHotelInformationDto getNewFilledExtendedDto(Hotel hotel){
        ExtendedHotelInformationDto dto = modelMapper.map(hotel, ExtendedHotelInformationDto.class);
        ArrivalTimeDto arrivalTimeDto = new ArrivalTimeDto();
        arrivalTimeDto.setCheckOut(hotel.getCheckOut());
        arrivalTimeDto.setCheckIn(hotel.getCheckIn());
        dto.setArrivalTime(arrivalTimeDto);
        return dto;
    }

    @Test
    public void hotelServiceSaveTest(){
        Hotel hotel = getNewFilledHotel();

        when(hotelRepository.save(hotel)).thenReturn(hotel);

        ExtendedHotelInformationDto dto = getNewFilledExtendedDto(hotel);
        ShortHotelInformationDto shortHotelInformationDto = hotelService.save(dto);

        assertNotNull(shortHotelInformationDto);
        verify(hotelRepository, times(1)).save(hotel);
    }


    @Test
    public void hotelServiceGetAllByFieldsTest(){
        List<Hotel> hotels = getListHotels(5);
        when(hotelRepository.findAll()).thenReturn(hotels);

        Map<String, String> params = new HashMap<>();
        params.put("city", "minsk");
        params.put("amenities", "amenity4");

        List<ShortHotelInformationDto> dtos = hotelService.getAllByFields(params);

        System.out.println(dtos);

        verify(hotelRepository, times(1)).findAll();
    }

    @Test
    public void hotelServiceGetHistogramTest(){
        List<Hotel> hotels = getListHotels(10);
        when(hotelRepository.findAll()).thenReturn(hotels);

        Map<String, Integer> histogram = hotelService.getHistogram("city");

        System.out.println(histogram);
    }
}
