package com.upc.data_jpa_api.repository;

import com.upc.data_jpa_api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}

