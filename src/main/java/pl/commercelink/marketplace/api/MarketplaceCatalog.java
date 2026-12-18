package pl.commercelink.marketplace.api;

import java.util.List;
import java.util.Optional;

/**
 * Read-only access to a marketplace's product catalog and the requirements it sets for creating products.
 * <p>
 * Every method throws {@link MarketplaceRateLimitedException} when the marketplace throttles the caller (HTTP 429).
 * <p>
 * Arguments (EAN, product name, category id) must be non-null; this is the contract, not checked at runtime.
 */
public interface MarketplaceCatalog {

    Optional<CatalogProduct> findByEan(String ean);

    List<CategorySuggestion> suggestCategories(String productName);

    /**
     * Only parameters that describe the product itself, not the offer. {@link ProductParameter#required()}
     * means required to create the product.
     *
     * @throws MarketplaceCategoryNotFoundException when the marketplace has no such category
     */
    List<ProductParameter> productParameters(String categoryId);

    ContentRules contentRules();
}
