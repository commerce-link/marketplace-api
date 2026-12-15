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
     *
     * @throws MarketplaceRateLimitedException for the whole call when the marketplace throttles the caller
     */
    List<ProductContent> read(List<String> productIds);
}
