package l4;

import java.math.BigDecimal;

public class Bill {
    private BigDecimal amount;
    private TaxType taxType;
    private TaxService taxService;

    public Bill(BigDecimal amount, TaxType taxType, TaxService taxService) {
        this.amount = amount;
        this.taxType = taxType;
        this.taxService = taxService;
    }

    public void payTaxes() {
        BigDecimal taxAmount = this.taxType.calculateTaxFor(amount);
        taxService.payOut(taxAmount);
    }

    public static void main(String[] args) {
        BigDecimal amount = BigDecimal.valueOf(70000.0);
        
        TaxType incomeTaxType = new IncomeTaxType();
        TaxType vataxType = new VATaxType();
        TaxType progressiveTaxType = new ProgressiveTaxType();
        
        TaxService taxService = new TaxService();

        Bill bill1 = new Bill(amount, incomeTaxType, taxService);
        Bill bill2 = new Bill(amount, vataxType, taxService);
        Bill bill3 = new Bill(amount, progressiveTaxType, taxService);

        bill1.payTaxes();
        bill2.payTaxes();
        bill3.payTaxes();   
    }
}
