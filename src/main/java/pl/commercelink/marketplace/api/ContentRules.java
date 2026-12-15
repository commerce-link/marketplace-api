package pl.commercelink.marketplace.api;

import java.util.Set;

/**
 * Limits a marketplace sets for the content of a product.
 *
 * @param allowedDescriptionTags HTML tags permitted in the description
 */
public record ContentRules(
        int minImageLongerSidePx,
        int maxImages,
        int maxNameLength,
        Set<String> allowedDescriptionTags
) {

    public ContentRules {
        allowedDescriptionTags = Set.copyOf(allowedDescriptionTags);
    }
}
