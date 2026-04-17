package com.example.lab.model.entity;

import com.example.lab.model.dto.BorrowRequestDto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MockDataStore {
    public static final Map<String, Equipment> equipments = new HashMap<>();
    public static final List<BorrowRequestDto> reservations = new ArrayList<>();

    static {
        equipments.put("LAB01", new Equipment("LAB01", "phòng lab imac", 1));
        equipments.put("EQ01", new Equipment("EQ01", "màn hình dell", 5));
        equipments.put("EQ02", new Equipment("EQ02", "cáp chuyển hdmi", 10));
    }
}