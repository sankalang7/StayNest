package com.sankalang.project.StayNest.service;

import com.sankalang.project.StayNest.dto.HotelDto;

public interface HotelService {

    HotelDto createNewHotel(HotelDto hotel);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id , HotelDto hotelDto);

    void deleteHotelById(Long id);

    void activateHotel(Long id);
}
