package org.example.students.Repo;

import org.example.students.Entity.SEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Srepo  extends JpaRepository<SEntity,Integer> {
}
