package pl.commercelink.marketplace.api;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class MarketplaceListedOfferTest {

    @Test
    void legacyConstructorLeavesProductIdEmpty() {
        // given / when
        MarketplaceListedOffer offer = new MarketplaceListedOffer("K", null, "t", 0, BigDecimal.ONE, true);

        // then
        assertNull(offer.productId());
    }

    @Test
    void keepsProductId() {
        // given / when
        MarketplaceListedOffer offer = new MarketplaceListedOffer("K", null, "t", 0, BigDecimal.ONE, true, "1338444465");

        // then
        assertEquals("1338444465", offer.productId());
    }
}
