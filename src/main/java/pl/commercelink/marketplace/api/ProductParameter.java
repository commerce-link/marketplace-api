package pl.commercelink.marketplace.api;

import java.math.BigDecimal;
import java.util.List;

/**
 * A product parameter of a marketplace category.
 *
 * @param required            required to create the product
 * @param values              allowed values of a {@link Type#DICTIONARY} parameter; null becomes an empty list
 * @param customValuesAllowed whether a value outside {@code values} is accepted
 * @param min                 lower bound of a numeric parameter, or null
 * @param max                 upper bound of a numeric parameter, or null
 */
public record ProductParameter(
        String id,
        String name,
        Type type,
        boolean required,
        String unit,
        List<DictionaryValue> values,
        boolean customValuesAllowed,
        BigDecimal min,
        BigDecimal max
) {

    public enum Type { DICTIONARY, INTEGER, FLOAT, STRING }

    public ProductParameter {
        values = values == null ? List.of() : values;
    }
}
