package com.iit.flightbooking.repositories;

import com.iit.flightbooking.entities.Traveler;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TravelerRepository extends MongoRepository<Traveler, String> {

    Traveler findByEmail(String email);

    Traveler findByPassportNo(String passportNo);

    boolean existsByEmailAndIdNot(String email, String id);

    boolean existsByPassportNoAndIdNot(String passportNo, String id);
}
