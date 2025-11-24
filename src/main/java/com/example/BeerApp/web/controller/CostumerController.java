package com.example.BeerApp.web.controller;

import com.example.BeerApp.services.CostumerService;
import com.example.BeerApp.web.model.CostumerDto;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customer")
public class CostumerController {

    private final CostumerService costumerService;

    public CostumerController(CostumerService costumerService) {
        this.costumerService = costumerService;
    }

    @GetMapping("/{costumerId}")
    public ResponseEntity<CostumerDto> getCostumer(@PathVariable UUID costumerId) {

        CostumerDto dto = costumerService.getCostumerById(costumerId);

        if (dto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity handlePost(@RequestBody CostumerDto costumerDto) {

        CostumerDto saved = costumerService.saveNewCostumer(costumerDto);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Location", saved.getId().toString());

        return new ResponseEntity<>(saved, headers, HttpStatus.CREATED);
    }

    @PutMapping("/{costumerId}")
    public ResponseEntity handlePut(@PathVariable UUID costumerId,
                                    @RequestBody CostumerDto costumerDto) {

        CostumerDto updated = costumerService.updateCostumer(costumerId, costumerDto);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{costumerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCostumer(@PathVariable UUID costumerId) {
        costumerService.deleteCostumer(costumerId);
    }
}
