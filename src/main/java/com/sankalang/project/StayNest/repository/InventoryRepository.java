package com.sankalang.project.StayNest.repository;

import com.sankalang.project.StayNest.entity.Inventory;
import com.sankalang.project.StayNest.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    void deleteByDateAfterAndRoom(LocalDate date, Room room);
}
