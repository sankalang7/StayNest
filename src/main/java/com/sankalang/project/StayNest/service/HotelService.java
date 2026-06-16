package com.sankalang.project.StayNest.service;

import com.sankalang.project.StayNest.dto.HotelDto;

public interface HotelService {

    HotelDto createNewHotel(HotelDto hotel);

    HotelDto getHotelById(Long id);
}
