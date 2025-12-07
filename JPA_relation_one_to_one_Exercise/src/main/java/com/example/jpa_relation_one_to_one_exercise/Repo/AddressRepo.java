package com.example.jpa_relation_one_to_one_exercise.Repo;

import com.example.jpa_relation_one_to_one_exercise.Models.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo extends JpaRepository<Address,Integer> {
    Address findAddressesById(Integer id);
}
