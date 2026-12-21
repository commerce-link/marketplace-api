# Marketplace API

This library defines a provider-agnostic API for integrating external marketplace systems into the CommerceLink platform. It provides a common set of interfaces and data models that marketplace provider implementations must adhere to, enabling seamless swapping or coexistence of different marketplace backends.

The core `MarketplaceProvider` interface supports order fetching, offer export, order status updates, shipment updates, and invoice updates.

## Provider Discovery

This library extends the [provider-api](https://github.com/commerce-link/provider-api) plugin system. The `MarketplaceProviderDescriptor` interface extends `ProviderDescriptor<MarketplaceProvider>` and serves as the SPI entry point for pluggable marketplace implementations.

Concrete implementations are discovered at runtime via `ServiceLoader`. See the [provider-api README](https://github.com/commerce-link/provider-api) for registration details.

## Product content and catalog (0.10.0)

Two optional, read-only capabilities used to move products between marketplaces. Both default to empty
(`MarketplaceProvider.productContent()`, `catalog()`), advertised by `supportsProductContent()` and
`supportsCatalog()` on the descriptor.

- `MarketplaceProductContent.read(productIds)` returns the content the marketplace holds for its catalog
  products (title, description, images, brand, EANs, category), uncleaned. The key is
  `MarketplaceListedOffer.productId` (the marketplace's own product id, added to listed offers in 0.10.0;
  null when the marketplace does not report one). Unknown ids are absent from the result. Allegro is never a
  content source: its API terms forbid reusing product content, so it does not implement this capability.
- `MarketplaceCatalog` describes the marketplace as a target: `findByEan`, `suggestCategories`,
  `productParameters` (only parameters of the product, with `required` meaning required to create it, plus
  `multipleChoices`, `maxLength` and `precision` limits) and
  `contentRules` (image, name and description limits).

Both throw `MarketplaceRateLimitedException` when the marketplace throttles the caller. Arguments (ids, EAN,
product name, category id) must be non-null. A rate limit fails the whole `read` call and discards batches
already read, so pass at most about one listing page of ids (~100) per call.

## Product creation (0.13.0)

`MarketplaceProvider.productCreation()` returns `Optional<MarketplaceProductCreation>`; the default is empty
(the marketplace cannot create products). Every call throws `MarketplaceRateLimitedException` on throttling.

- `uploadImage(content, contentType)` uploads the image file (`image/jpeg`, `image/png` or `image/webp`)
  and returns the address to put in a `ProductDraft`, or empty when the marketplace refuses the image.
- `submit(draft)` makes one request and returns a `ProductSubmission`: `Submitted` (accepted, may still be
  pending), `Duplicate` (a catalog product with the same EANs exists; carries its id) or `Rejected` (with the
  marketplace's messages). Any exception other than `MarketplaceRateLimitedException` means the outcome is
  unknown: the product may have been created, so do not blindly resubmit; check `status` or look it up by EAN.
- `status(productId)` returns `PENDING`, `LISTED` (with the catalog product id) or `NOT_FOUND`.

`ContentRules` gained `maxDescriptionBytes` (null = no limit; the 4-argument constructor still works), and
`MarketplaceCatalog.productParameters` throws `MarketplaceCategoryNotFoundException` for an unknown category.

## Customer returns (0.6.0)

`MarketplaceProvider.returns()` returns `Optional<MarketplaceReturns>`; the default is empty, meaning
the marketplace has no returns API and the app skips both return import and return decisions for it.
`MarketplaceReturns` = `fetchReturns()` (stateless poll), `refundReturn(...)` (idempotent by
`ReturnRefund.idempotencyKey`), `rejectReturn(...)` (idempotent by live state).
`MarketplaceReturn.Item.offerKey` is the key used at order import (`MarketplaceProduct.manufacturerCode`);
the app hands it back verbatim in `ReturnRefund.Item.offerKey`. `ReturnRefund.idempotencyKey` is stable across
redeliveries; a marketplace without native idempotency must gate the refund on the live return state.
`refundReturn` is called once per accepted batch (partial refunds add up on the marketplace side).
`MarketplaceReturn.referenceNumber` is the marketplace's buyer-facing reference (e.g. Allegro `XGQX/2026`),
optional; consumers fall back to `externalReturnId`.

### MarketplaceReturnStatus

Consumers persist these constant names (the app stores them on `RMA.externalReturnStatus` via
`@DynamoDBTypeConvertedEnum`). Renaming or removing a constant is a breaking change — bump the major
version, and never roll an app back past a release that introduced a new constant: a stored string with
no matching constant throws on read, and because the returns lookup queries the whole store partition,
one bad record breaks both returns import and the RMA search for that entire store.
