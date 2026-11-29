package l4;

import java.math.BigDecimal;

public class IncomeTaxType extends TaxType {
    @Override 
    public BigDecimal calculateTaxFor(BigDecimal taxAmount) {
        double tax = 0.13;
        return taxAmount.multiply(BigDecimal.valueOf(tax));
    } 
}
