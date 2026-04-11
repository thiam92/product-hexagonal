package com.example.product.infrastructure.jpa.campagne;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataCampagneRepository extends JpaRepository<CampagneEntity,Long> {

}
