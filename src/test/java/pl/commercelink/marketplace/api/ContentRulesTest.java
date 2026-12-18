package pl.commercelink.marketplace.api;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ContentRulesTest {

    @Test
    void contentRulesWithoutDescriptionLimitKeepsOldConstructor() {
        // when
        ContentRules rules = new ContentRules(400, 16, 75, Set.of("p"));

        // then
        assertNull(rules.maxDescriptionBytes());
    }

    @Test
    void descriptionLimitIsKeptWhenGiven() {
        // when
        ContentRules rules = new ContentRules(400, 16, 75, Set.of("p"), 40000);

        // then
        assertEquals(40000, rules.maxDescriptionBytes());
    }
}
