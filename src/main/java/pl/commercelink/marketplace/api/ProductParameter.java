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
 * @param multipleChoices     whether the product may carry several values of this parameter
 * @param maxLength           maximum number of characters of a {@link Type#STRING} value, or null
 * @param precision           allowed number of decimal places of a {@link Type#FLOAT} value, or null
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
        BigDecimal max,
        boolean multipleChoices,
        Integer maxLength,
        Integer precision
) {

    public enum Type { DICTIONARY, INTEGER, FLOAT, STRING }

    public ProductParameter {
        values = values == null ? List.of() : values;
    }

    public ProductParameter(String id, String name, Type type, boolean required, String unit, List<DictionaryValue> values,
                            boolean customValuesAllowed, BigDecimal min, BigDecimal max) {
        this(id, name, type, required, unit, values, customValuesAllowed, min, max, false, null, null);
    }
}
