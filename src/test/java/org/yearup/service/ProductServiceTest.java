package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@DirtiesContext
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class ProductServiceTest
{
    @Autowired
    private ProductRepository productRepository;

    @Test
    public void search_withNoFilters_shouldReturn_allProducts()
    {
        // arrange
        ProductService service = new ProductService(productRepository);

        // act
        List<Product> actual = service.search(null, null, null, null);

        // assert
        assertEquals(12, actual.size(), "Because the test database has 12 products.");
    }

    @Test
    public void update_shouldSave_theNewStock()
    {
        // arrange
        ProductService service = new ProductService(productRepository);
        int id = productRepository.findAll().get(0).getProductId();
        Product changes = new Product(0, "Smartphone", new BigDecimal("499.99"), 1,
                "Updated", "Black", 77, false, "smartphone.jpg");

        // act
        service.update(id, changes);

        // assert
        assertEquals(77, service.getById(id).getStock(), "Because stock was updated to 77.");
    }
}