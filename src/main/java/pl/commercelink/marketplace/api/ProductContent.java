package pl.commercelink.marketplace.api;

import java.util.List;

/**
 * Content of one catalog product as held by a marketplace.
 *
 * @param imageUrls null becomes an empty list
 * @param eans      null becomes an empty list
 */
public record ProductContent(
        String productId,
        String title,
        String description,
        List<String> imageUrls,
        String brand,
        List<String> eans,
        String categoryId,
        String categoryName
) {

    public ProductContent {
        imageUrls = imageUrls == null ? List.of() : imageUrls;
        eans = eans == null ? List.of() : eans;
    }
}
