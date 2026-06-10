package com.example.waitlist.controller;

import com.example.waitlist.dto.CreateWaitlistRequest;
import com.example.waitlist.dto.WaitlistResponse;
import com.example.waitlist.service.WaitlistService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/waitlist")
public class WaitlistController {

    private final WaitlistService waitlistService;

    public WaitlistController(WaitlistService waitlistService) {
        this.waitlistService = waitlistService;
    }

    @PostMapping
    public ResponseEntity<WaitlistResponse> create(@Valid @RequestBody CreateWaitlistRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(waitlistService.create(request));
    }

    @GetMapping
    public List<WaitlistResponse> findAll() {
        return waitlistService.findAll();
    }

    @GetMapping("/{id}")
    public WaitlistResponse findById(@PathVariable UUID id) {
        return waitlistService.findById(id);
    }
}
