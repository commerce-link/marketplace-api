package pl.commercelink.marketplace.api;

import java.util.List;

/**
 * Read-only access to the product content (title, description, images, EANs, category) a marketplace
 * holds for its catalog products, keyed by {@link MarketplaceListedOffer#productId()}.
 */
public interface MarketplaceProductContent {

    /**
     * Content is returned as the marketplace holds it; in particular the description is not cleaned.
     * Ids the marketplace does not know are absent from the result.
     * <p>
     * {@code productIds} and its elements must be non-null (contract, not checked at runtime). Pass at most about
     * one listing page of ids (~100) per call: a rate limit fails the whole call and batches already read are
     * discarded.
     *
     * @throws MarketplaceRateLimitedException for the whole call when the marketplace throttles the caller
     */
    List<ProductContent> read(List<String> productIds);
}
