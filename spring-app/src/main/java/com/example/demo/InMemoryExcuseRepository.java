package com.example.demo;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryExcuseRepository implements ExcuseRepository {

    private final List<Excuse> excuses = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public InMemoryExcuseRepository() {
        excuses.add(new Excuse("My dog ate my homework"));
        excuses.get(0).setId(idGenerator.getAndIncrement());
        excuses.add(new Excuse("I thought it was due next week"));
        excuses.get(1).setId(idGenerator.getAndIncrement());
        excuses.add(new Excuse("The WiFi was down"));
        excuses.get(2).setId(idGenerator.getAndIncrement());
        excuses.add(new Excuse("Aliens abducted my computer"));
        excuses.get(3).setId(idGenerator.getAndIncrement());
    }

    @Override
    public List<Excuse> findAll() {
        return new ArrayList<>(excuses);
    }

    @Override
    public Optional<Excuse> findById(Long id) {
        return excuses.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    @Override
    public Excuse save(Excuse excuse) {
        if (excuse.getId() == null) {
            excuse.setId(idGenerator.getAndIncrement());
            excuses.add(excuse);
        } else {
            excuses.removeIf(e -> e.getId().equals(excuse.getId()));
            excuses.add(excuse);
        }
        return excuse;
    }

    @Override
    public void deleteById(Long id) {
        excuses.removeIf(e -> e.getId().equals(id));
    }
}
