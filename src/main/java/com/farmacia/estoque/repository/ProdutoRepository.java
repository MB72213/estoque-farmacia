package com.farmacia.estoque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.farmacia.estoque.model.ProdutoFarmaceutico;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutoFarmaceutico, Long> {
}