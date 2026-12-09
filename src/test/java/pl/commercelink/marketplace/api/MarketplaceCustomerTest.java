package pl.commercelink.marketplace.api;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class MarketplaceCustomerTest {

    private MarketplaceOrder orderWith(PickupPoint pickupPoint) {
        return new MarketplaceOrder("o-1", null, List.of(),
                new MarketplaceOrder.Shipping(BigDecimal.ZERO, "INPOST", pickupPoint, LocalDate.of(2026, 9, 3)),
                "DirectDebit", "tx-1");
    }

    @Test
    @DisplayName("the order carries the chosen pickup point and its carrier")
    void theOrderCarriesTheChosenPickupPoint() {
        MarketplaceOrder order = orderWith(new PickupPoint("KRA01M"));

        assertEquals("KRA01M", order.shipping().pickupPoint().code());
        assertEquals("INPOST", order.shipping().carrier());
        assertEquals(LocalDate.of(2026, 9, 3), order.shipping().estimatedShippingAt());
    }

    @Test
    @DisplayName("a marketplace supplying only the shipping cost leaves the rest unset")
    void shippingOfCostLeavesTheRestUnset() {
        MarketplaceOrder order = new MarketplaceOrder("o-2", null, List.of(),
                MarketplaceOrder.Shipping.of(BigDecimal.ZERO),
                "DirectDebit", "tx-2");

        assertEquals(BigDecimal.ZERO, order.shipping().cost());
        assertNull(order.shipping().carrier());
        assertNull(order.shipping().pickupPoint());
        assertNull(order.shipping().estimatedShippingAt());
    }

    @Test
    @DisplayName("an address built without a company line has none")
    void addressWithoutCompanyLineHasNone() {
        MarketplaceCustomer.Address address = new MarketplaceCustomer.Address(
                "Anna Nowak", "500600700", "Testowa 1", "00-001", "Warszawa", "PL");

        assertNull(address.company());
        assertEquals("Anna Nowak", address.name());
        assertEquals("500600700", address.phone());
        assertEquals("PL", address.country());
    }

    @Test
    @DisplayName("an address keeps the company line the buyer typed for it")
    void addressKeepsItsCompanyLine() {
        MarketplaceCustomer.Address address = new MarketplaceCustomer.Address(
                "Anna Nowak", "Hala sportowa", "500600700", "Testowa 1", "00-001", "Warszawa", "PL");

        assertEquals("Hala sportowa", address.company());
        assertEquals("Testowa 1", address.street());
    }
}
