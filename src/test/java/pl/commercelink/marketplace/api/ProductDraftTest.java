package pl.commercelink.marketplace.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductDraftTest {

    @Test
    void parameterValueTurnsNullListsIntoEmpty() {
        // when
        ProductDraft.ParameterValue value = new ProductDraft.ParameterValue("1", null, null);

        // then
        assertTrue(value.valueIds().isEmpty());
        assertTrue(value.values().isEmpty());
    }
}
