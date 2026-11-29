package l4;

import java.math.BigDecimal;

public class ProgressiveTaxType extends TaxType {
    @Override 
    public BigDecimal calculateTaxFor(BigDecimal taxAmount) {
        double comparedAmount = 100000.0;
        double tax = 0.15;

        if (taxAmount.compareTo(BigDecimal.valueOf(comparedAmount)) < 0) {
            tax = 0.1;
        }
        
        return taxAmount.multiply(BigDecimal.valueOf(tax));
    }
}