package pl.commercelink.marketplace.api;

import java.util.Set;

/**
 * Limits a marketplace sets for the content of a product.
 *
 * @param allowedDescriptionTags HTML tags permitted in the description
 * @param maxDescriptionBytes    maximum size of the description in bytes; null when the marketplace sets no limit
 */
public record ContentRules(
        int minImageLongerSidePx,
        int maxImages,
        int maxNameLength,
        Set<String> allowedDescriptionTags,
        Integer maxDescriptionBytes
) {

    public ContentRules {
        allowedDescriptionTags = Set.copyOf(allowedDescriptionTags);
    }

    public ContentRules(int minImageLongerSidePx, int maxImages, int maxNameLength, Set<String> allowedDescriptionTags) {
        this(minImageLongerSidePx, maxImages, maxNameLength, allowedDescriptionTags, null);
    }
}
