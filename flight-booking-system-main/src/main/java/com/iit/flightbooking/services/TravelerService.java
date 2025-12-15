package com.iit.flightbooking.services;

import com.iit.flightbooking.entities.Traveler;
import java.util.List;

public interface TravelerService {

    Traveler create(Traveler traveler);

    List<Traveler> findAll();

    Traveler findById(String id);

    Traveler update(String id, Traveler traveler);

    void deleteById(String id);
}
