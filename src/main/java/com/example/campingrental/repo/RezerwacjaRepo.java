package com.example.campingrental.repo;

import com.example.campingrental.entity.Rezerwacja;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RezerwacjaRepo extends JpaRepository<Rezerwacja, Long> {}
