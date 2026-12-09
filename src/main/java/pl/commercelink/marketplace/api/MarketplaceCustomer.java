package pl.commercelink.marketplace.api;

public record MarketplaceCustomer(
        CustomerType customerType,
        String name,
        String company,
        String email,
        String phone,
        String taxId,
        Address billingAddress,
        Address shippingAddress
) {

    public enum CustomerType {
        INDIVIDUAL, COMPANY
    }

    /**
     * @param company the company line of this address as the buyer typed it (a company, or a hint for the courier such
     *                as a building's name); null when the marketplace has none or does not send it per address. It can
     *                differ from {@link MarketplaceCustomer#company()}, the company the buyer gave for the invoice.
     */
    public record Address(
            String name,
            String company,
            String phone,
            String street,
            String postalCode,
            String city,
            String country
    ) {

        /** An address without a company line, for marketplaces that do not send one. */
        public Address(String name, String phone, String street, String postalCode, String city, String country) {
            this(name, null, phone, street, postalCode, city, country);
        }
    }
}
