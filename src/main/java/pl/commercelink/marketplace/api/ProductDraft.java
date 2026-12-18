package pl.commercelink.marketplace.api;

import java.util.List;

/**
 * A product to create in the marketplace's catalog.
 *
 * @param imageUrls addresses returned by {@link MarketplaceProductCreation#uploadImage}
 */
public record ProductDraft(
        String name,
        String categoryId,
        String description,
        List<String> imageUrls,
        List<ParameterValue> parameters
) {

    /**
     * @param valueIds ids of dictionary values; empty for a free-form parameter
     * @param values   free-form values; empty for a dictionary parameter
     */
    public record ParameterValue(String parameterId, List<String> valueIds, List<String> values) {

        public ParameterValue {
            valueIds = valueIds == null ? List.of() : List.copyOf(valueIds);
            values = values == null ? List.of() : List.copyOf(values);
        }
    }
}
