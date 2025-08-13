package com.test.dynamic_datasoure_manager.Entity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CscUserPropertiesRepository extends JpaRepository<CscUserProperties, Long> {
    Optional<CscUserProperties> findById(Long userId);

    Optional<CscUserProperties> findByUserName(String user);
}
