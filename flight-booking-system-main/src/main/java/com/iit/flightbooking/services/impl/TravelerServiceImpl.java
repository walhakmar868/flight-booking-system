package com.iit.flightbooking.services.impl;

import com.iit.flightbooking.entities.Traveler;
import com.iit.flightbooking.repositories.TravelerRepository;
import com.iit.flightbooking.services.TravelerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TravelerServiceImpl implements TravelerService {

    private final TravelerRepository travelerRepository;

    @Override
    public Traveler create(Traveler traveler) {
        return travelerRepository.save(traveler); // No transaction needed
    }

    @Override
    public List<Traveler> findAll() {
        return travelerRepository.findAll();
    }

    @Override
    public Traveler findById(String id) {
        return travelerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Traveler not found with id: " + id));
    }

    @Override
    public Traveler update(String id, Traveler traveler) {
        Traveler existing = findById(id);
        existing.setFirstName(traveler.getFirstName());
        existing.setLastName(traveler.getLastName());
        existing.setEmail(traveler.getEmail());
        existing.setPhone(traveler.getPhone());
        existing.setPassportNo(traveler.getPassportNo());
        existing.setAddress(traveler.getAddress());
        return travelerRepository.save(existing);
    }

    @Override
    public void deleteById(String id) {
        Traveler existing = findById(id);
        travelerRepository.delete(existing);
    }
}
