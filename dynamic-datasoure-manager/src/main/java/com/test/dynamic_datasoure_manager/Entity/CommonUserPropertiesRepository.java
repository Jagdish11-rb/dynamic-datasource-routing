package com.test.dynamic_datasoure_manager.Entity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CommonUserPropertiesRepository extends JpaRepository<CommonUserProperties, Long> {
    Optional<CommonUserProperties> findById(Long userId);

    Optional<CommonUserProperties> findByUserName(String user);
}
