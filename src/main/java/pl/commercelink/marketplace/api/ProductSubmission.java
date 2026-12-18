package pl.commercelink.marketplace.api;

import java.util.List;

/**
 * The marketplace's answer to a submitted {@link ProductDraft}.
 */
public sealed interface ProductSubmission {

    /** The marketplace accepted the draft; the product may still be pending. */
    record Submitted(String productId) implements ProductSubmission {
    }

    /** A product with the same EANs already exists in the catalog. */
    record Duplicate(String existingProductId, List<String> eans) implements ProductSubmission {
    }

    /** The marketplace refused the draft; messages say why. */
    record Rejected(List<String> messages) implements ProductSubmission {
    }
}
