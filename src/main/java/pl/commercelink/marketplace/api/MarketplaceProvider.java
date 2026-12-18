package pl.commercelink.marketplace.api;

import java.util.List;
import java.util.Optional;

public interface MarketplaceProvider {

    List<MarketplaceOrder> fetchOrders();

    void exportOffers(List<MarketplaceOffer> toPublish, List<MarketplaceOffer> toRemove);

    default void exportOffers(List<MarketplaceOffer> toPublish,
                              List<MarketplaceOffer> toRemove,
                              MarketplaceExportReport report) {
        exportOffers(toPublish, toRemove);
    }

    /**
     * Accepts the order on the marketplace. Implementations must be idempotent: the same order
     * may be accepted more than once, because lifecycle events are delivered at-least-once and
     * the caller may re-issue an accept for an order it has already accepted. A repeated accept
     * must therefore be a no-op rather than an error. Where the marketplace rejects a repeated
     * accept, gate the call on the order's live state on the marketplace — never on locally
     * cached state, which goes stale as soon as the order is changed on the marketplace panel.
     */
    void acceptOrder(String externalOrderId);

    /**
     * Marks the order as shipped. All {@link ShipmentUpdate} fields may be null when the
     * shipment carries no tracking data (e.g. personal collection) — implementations must
     * skip tracking-specific calls in that case. Whether the order is still marked as
     * shipped without a tracking number is left to the implementation, as some marketplaces
     * reject a ship transition that has no registered tracking number.
     */
    void shipOrder(String externalOrderId, ShipmentUpdate update);

    void cancelOrder(String externalOrderId);

    default void completeOrder(String externalOrderId) {
    }

    void updateInvoice(String externalOrderId, InvoiceUpdate update);

    /**
     * Customer-returns support. Empty when the marketplace exposes no returns API; the app then
     * never imports returns from, nor pushes return decisions to, this marketplace.
     */
    default Optional<MarketplaceReturns> returns() {
        return Optional.empty();
    }

    /**
     * Read-only listing of the seller's offers on the marketplace. Empty when the marketplace
     * exposes no such API; the app then cannot link foreign offers to products for it.
     */
    default Optional<MarketplaceOffers> offers() {
        return Optional.empty();
    }

    /**
     * Read-only access to the product content the marketplace holds. Empty when the marketplace
     * exposes none, or its terms forbid reusing it; the app then cannot copy content from it.
     */
    default Optional<MarketplaceProductContent> productContent() {
        return Optional.empty();
    }

    /**
     * Read-only access to the marketplace's catalog and product requirements. Empty when the
     * marketplace exposes no such API; the app then cannot prepare products for it.
     */
    default Optional<MarketplaceCatalog> catalog() {
        return Optional.empty();
    }

    /**
     * Creating products in the marketplace's catalog. Empty when the marketplace exposes no such
     * API; the app then cannot create products on it.
     */
    default Optional<MarketplaceProductCreation> productCreation() {
        return Optional.empty();
    }
}
