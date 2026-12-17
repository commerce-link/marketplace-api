package pl.commercelink.marketplace.api;

/**
 * @param productId the catalog product id once {@link State#LISTED}; otherwise null
 */
public record ProductStatus(State state, String productId) {

    public enum State {
        PENDING,
        LISTED,
        NOT_FOUND
    }
}
