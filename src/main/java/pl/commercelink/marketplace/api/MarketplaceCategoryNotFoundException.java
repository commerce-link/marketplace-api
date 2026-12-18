package pl.commercelink.marketplace.api;

/**
 * The marketplace has no category with the given id.
 */
public class MarketplaceCategoryNotFoundException extends RuntimeException {

    public MarketplaceCategoryNotFoundException(String categoryId) {
        super("Marketplace category not found: " + categoryId);
    }
}
