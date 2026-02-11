package com.helpaa.errand_api.repository;

import com.helpaa.errand_api.entity.Errand;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ErrandRepository extends JpaRepository<Errand, Long> {
}
