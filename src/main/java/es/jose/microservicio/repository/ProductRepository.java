package es.jose.microservicio.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import es.jose.microservicio.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // aquí puedes añadir consultas personalizadas si las necesitas
	Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
}

