package com.example.BeerApp.services;

import com.example.BeerApp.web.model.CostumerDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
public class CostumerServiceImp implements CostumerService {

    private final Map<UUID, CostumerDto> costumerMap = new HashMap<>();

    @Override
    public CostumerDto getCostumerById(UUID costumerId) {
        return costumerMap.get(costumerId);
    }

    @Override
    public CostumerDto saveNewCostumer(CostumerDto costumerDto) {
        UUID newId = UUID.randomUUID();

        CostumerDto saved = CostumerDto.builder()
                .id(newId)
                .name(costumerDto.getName())
                .build();

        costumerMap.put(newId, saved);
        return saved;
    }

    @Override
    public CostumerDto updateCostumer(UUID costumerId, CostumerDto costumerDto) {
        CostumerDto existing = costumerMap.get(costumerId);

        if (existing == null) {
            return null;
        }

        CostumerDto updated = CostumerDto.builder()
                .id(costumerId)
                .name(costumerDto.getName())
                .build();

        costumerMap.put(costumerId, updated);
        return updated;
    }

    @Override
    public void deleteCostumer(UUID costumerId) {
        costumerMap.remove(costumerId);
        log.debug("Costumer with id {} deleted", costumerId);
    }
}
