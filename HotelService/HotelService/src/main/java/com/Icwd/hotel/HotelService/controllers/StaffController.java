package com.Icwd.hotel.HotelService.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/staffs")
public class StaffController {

    @GetMapping
    public ResponseEntity<List<String>> getStaffs() {

        // Step 1: Create list
        List<String> list = Arrays.asList("Ram", "Shyam", "Seeta", "Sangeeta");

        // Step 2: Return response
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}