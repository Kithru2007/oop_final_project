package com.oop_final.oop_final.trainer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface TrainerRepository  extends JpaRepository<Trainer, Long> {

}
