package pl.commercelink.marketplace.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductParameterTest {

    @Test
    void nullValuesBecomeEmpty() {
        // when
        ProductParameter parameter = new ProductParameter("1", "Color", ProductParameter.Type.STRING, true, null, null, false, null, null);

        // then
        assertTrue(parameter.values().isEmpty());
    }
}
