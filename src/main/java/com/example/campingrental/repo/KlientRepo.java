package com.example.campingrental.repo;

import com.example.campingrental.entity.Klient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KlientRepo extends JpaRepository<Klient, Long> {}