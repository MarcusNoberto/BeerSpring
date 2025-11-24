package com.example.BeerApp.services;

import com.example.BeerApp.web.model.CostumerDto;

import java.util.UUID;

public interface CostumerService {

    CostumerDto getCostumerById(UUID costumerId);

    CostumerDto saveNewCostumer(CostumerDto costumerDto);

    CostumerDto updateCostumer(UUID costumerId, CostumerDto costumerDto);

    void deleteCostumer(UUID costumerId);
}
