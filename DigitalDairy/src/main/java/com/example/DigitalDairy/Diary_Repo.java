package com.example.DigitalDairy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Diary_Repo extends JpaRepository<Diary , Long> {
}
