package pl.commercelink.marketplace.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductContentTest {

    @Test
    void nullListsBecomeEmpty() {
        // when
        ProductContent content = new ProductContent("p1", "Title", "Description", null, "Brand", null, "c1", "Category");

        // then
        assertTrue(content.imageUrls().isEmpty());
        assertTrue(content.eans().isEmpty());
    }
}
