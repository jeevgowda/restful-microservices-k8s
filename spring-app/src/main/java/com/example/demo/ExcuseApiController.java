package com.example.demo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/excuses")
@Tag(name = "Excuse API", description = "CRUD operations for funny excuses")
public class ExcuseApiController {

    private final ExcuseService excuseService;

    public ExcuseApiController(ExcuseService excuseService) {
        this.excuseService = excuseService;
    }

    @GetMapping
    @Operation(summary = "Get all excuses")
    public List<Excuse> getAllExcuses() {
        return excuseService.getAllExcuses();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get excuse by ID")
    public ResponseEntity<Excuse> getExcuseById(@PathVariable Long id) {
        Excuse excuse = excuseService.getExcuseById(id);
        if (excuse != null) {
            return ResponseEntity.ok(excuse);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Operation(summary = "Create a new excuse")
    public Excuse createExcuse(@RequestBody Excuse excuse) {
        return excuseService.saveExcuse(excuse);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an excuse")
    public ResponseEntity<Excuse> updateExcuse(@PathVariable Long id, @RequestBody Excuse excuse) {
        Excuse existing = excuseService.getExcuseById(id);
        if (existing != null) {
            excuse.setId(id);
            return ResponseEntity.ok(excuseService.saveExcuse(excuse));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an excuse")
    public ResponseEntity<Void> deleteExcuse(@PathVariable Long id) {
        Excuse existing = excuseService.getExcuseById(id);
        if (existing != null) {
            excuseService.deleteExcuse(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
