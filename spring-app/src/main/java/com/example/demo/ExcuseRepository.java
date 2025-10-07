package com.example.demo;

import java.util.List;
import java.util.Optional;

public interface ExcuseRepository {
    List<Excuse> findAll();
    Optional<Excuse> findById(Long id);
    Excuse save(Excuse excuse);
    void deleteById(Long id);
}
