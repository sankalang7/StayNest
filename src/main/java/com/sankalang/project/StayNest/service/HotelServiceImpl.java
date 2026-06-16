package com.sankalang.project.StayNest.service;

import com.sankalang.project.StayNest.dto.HotelDto;
import com.sankalang.project.StayNest.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService{

   private final HotelRepository hotelRepository;
   private final ModelMapper modelMapper;


    @Override
    public HotelDto createNewHotel(HotelDto hotel) {
        return null;
    }

    @Override
    public HotelDto getHotelById(Long id) {
        return null;
    }
}
