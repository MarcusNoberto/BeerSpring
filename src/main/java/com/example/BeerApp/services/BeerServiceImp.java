package com.example.BeerApp.services;

import com.example.BeerApp.web.model.BeerDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
@Slf4j
@Service
public class BeerServiceImp implements BeerService {

    private final Map<UUID, BeerDto> beerMap = new HashMap<>();


    @Override
    public BeerDto getBeerById(UUID beerId) {
        return beerMap.get(beerId);
    }

    @Override
    public BeerDto saveNewBeer(BeerDto beerDto) {
        UUID newId = UUID.randomUUID();
        BeerDto savedDto = BeerDto.builder()
                .id(newId)
                .beerName(beerDto.getBeerName())
                .beerStyle(beerDto.getBeerStyle())
                .upc(beerDto.getUpc())
                .build();

        beerMap.put(newId, savedDto);
        return savedDto;
    }

    @Override
    public BeerDto updateBeer(UUID beerId, BeerDto beerDto) {
        BeerDto existing = beerMap.get(beerId);

        if (existing == null) {
            return null;
        }

        BeerDto updated = BeerDto.builder()
                .id(beerId)
                .beerName(beerDto.getBeerName())
                .beerStyle(beerDto.getBeerStyle())
                .upc(beerDto.getUpc())
                .build();

        beerMap.put(beerId, updated);
        return updated;
    }

    @Override
    public void deleteBeer(UUID beerId) {
        beerMap.remove(beerId);
        log.debug("Beer with id {} has been deleted", beerId);
    }
}
