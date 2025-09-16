package es.jose.microservicio.service;

import es.jose.microservicio.dto.ProductDTO;
import es.jose.microservicio.model.Product;
import es.jose.microservicio.repository.ProductRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductDTO> getAll() {
        return productRepository.findAll()
                .stream()
                .map(ProductDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public Page<ProductDTO> getAllByName(int page, int size, String name) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
        Page<Product> result;
        if (name == null || name.isEmpty()) {
            result = productRepository.findAll(pageable);
        } else {
            result = productRepository.findByNameContainingIgnoreCase(name, pageable);
        }
        return result.map(ProductDTO::fromEntity);
    }

    public ProductDTO getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        return ProductDTO.fromEntity(product);
    }

    public ProductDTO create(ProductDTO dto) {
        Product product = dto.toEntity();
        product = productRepository.save(product);
        return ProductDTO.fromEntity(product);
    }

    public ProductDTO update(Long id, ProductDTO dto) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());

        Product updated = productRepository.save(existing);
        return ProductDTO.fromEntity(updated);
    }

    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
        productRepository.deleteById(id);
    }
}
