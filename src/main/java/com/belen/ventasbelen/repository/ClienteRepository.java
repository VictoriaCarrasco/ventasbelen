package com.belen.ventasbelen.repository;

import com.belen.ventasbelen.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}

