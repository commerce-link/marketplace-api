package pl.commercelink.marketplace.api;

/**
 * @param path category names from the root to the leaf joined with {@code " > "}
 */
public record CategorySuggestion(String id, String path) {
}
