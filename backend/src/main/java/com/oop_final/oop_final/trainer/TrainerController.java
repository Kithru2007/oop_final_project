package com.oop_final.oop_final.trainer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/trainers")

@CrossOrigin(origins = "*")

public class TrainerController {

    @Autowired
    private TrainerService trainerService;

    @PostMapping
    public ResponseEntity<Trainer> create(@RequestBody Trainer trainer){
        Trainer saved = trainerService.createTrainer(trainer);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public List<Trainer> getAll(){
        return trainerService.getAllTrainers();
    }

}
