package com.jetset.fly.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jetset.fly.model.Class;

public interface ClassRepository extends JpaRepository<Class, Long> {
    Optional<Class> findByName(String name);

    Optional<Class> findByNameIgnoreCase(String name);

    List<Class> findByStatus(String status);
}
