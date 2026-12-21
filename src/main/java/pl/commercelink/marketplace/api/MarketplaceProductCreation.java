package pl.commercelink.marketplace.api;

import java.util.Optional;

/**
 * Creating products in the marketplace's catalog. Every call throws {@link MarketplaceRateLimitedException}
 * when the marketplace throttles the caller.
 */
public interface MarketplaceProductCreation {

    /**
     * Uploads the image file itself, so the marketplace never has to fetch it from a third-party address.
     *
     * @param content     the bytes of the image file
     * @param contentType one of {@code image/jpeg}, {@code image/png}, {@code image/webp}
     * @return the address to put in a draft; empty when the marketplace refuses the image
     */
    Optional<String> uploadImage(byte[] content, String contentType);

    /**
     * Sends the draft in one request. Any exception other than {@link MarketplaceRateLimitedException}
     * means the outcome is unknown: the product may or may not have been created.
     */
    ProductSubmission submit(ProductDraft draft);

    ProductStatus status(String productId);
}
