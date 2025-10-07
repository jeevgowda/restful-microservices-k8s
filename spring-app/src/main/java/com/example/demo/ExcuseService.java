package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExcuseService {

    private final ExcuseRepository repository;

    public ExcuseService(ExcuseRepository repository) {
        this.repository = repository;
    }

    public Excuse getRandomExcuse() {
        List<Excuse> all = repository.findAll();
        if (all.isEmpty()) return null;
        int index = (int) (Math.random() * all.size());
        return all.get(index);
    }

    public List<Excuse> getAllExcuses() {
        return repository.findAll();
    }

    public Excuse getExcuseById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Excuse saveExcuse(Excuse excuse) {
        return repository.save(excuse);
    }

    public void deleteExcuse(Long id) {
        repository.deleteById(id);
    }
}
