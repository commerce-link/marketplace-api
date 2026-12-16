package pl.commercelink.marketplace.api;

import java.math.BigDecimal;
import java.util.List;

/**
 * An offer as it currently exists on the marketplace.
 *
 * @param sellerOfferKey key the seller assigned to the offer; see {@link MarketplaceProduct#sellerOfferKey()}
 * @param eans           EAN codes of the offered product; never null
 * @param productId      the marketplace's own product identifier (Empik {@code product_sku}), the key of
 *                       {@code MarketplaceProductContent.read}; null when the marketplace does not provide it
 */
public record MarketplaceListedOffer(
        String sellerOfferKey,
        List<String> eans,
        String title,
        long quantity,
        BigDecimal price,
        boolean active,
        String productId
) {

    public MarketplaceListedOffer {
        eans = eans == null ? List.of() : eans;
    }

    public MarketplaceListedOffer(String sellerOfferKey, List<String> eans, String title, long quantity,
                                  BigDecimal price, boolean active) {
        this(sellerOfferKey, eans, title, quantity, price, active, null);
    }
}
