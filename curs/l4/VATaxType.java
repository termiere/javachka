package l4;

import java.math.BigDecimal;

public class VATaxType extends TaxType {
    @Override 
    public BigDecimal calculateTaxFor(BigDecimal taxAmount) {
        double tax = 0.18;
        return taxAmount.multiply(BigDecimal.valueOf(tax));
    } 
}
