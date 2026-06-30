package com.sankalang.project.StayNest.service;

import com.sankalang.project.StayNest.entity.Room;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteFutureInventories(Room room);
}
