import java.math.*;
public class BillCalculator {
    private final BigDecimal fixed,service,vatRate;
    public BillCalculator(){this(new BigDecimal("50.00"),new BigDecimal("20.00"),new BigDecimal("5.00"));}
    public BillCalculator(BigDecimal fixed,BigDecimal service,BigDecimal vatRate){this.fixed=fixed;this.service=service;this.vatRate=vatRate;}
    public BigDecimal energy(long units){long[] limits={75,125,100,100};BigDecimal[] rates={new BigDecimal("5.00"),new BigDecimal("6.50"),new BigDecimal("7.50"),new BigDecimal("8.00"),new BigDecimal("9.00")};BigDecimal sum=BigDecimal.ZERO;long left=units;for(int i=0;i<limits.length&&left>0;i++){long n=Math.min(left,limits[i]);sum=sum.add(rates[i].multiply(BigDecimal.valueOf(n)));left-=n;}if(left>0)sum=sum.add(rates[4].multiply(BigDecimal.valueOf(left)));return sum.setScale(2,RoundingMode.HALF_UP);}
    public Electricity_Bill calculate(String owner,String cid,String month,int year,long units){BigDecimal energy=energy(units),subtotal=energy.add(fixed).add(service),tax=subtotal.multiply(vatRate).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP);return new Electricity_Bill(owner,cid,month,year,units,energy,fixed,service,tax,subtotal.add(tax),java.time.LocalDate.now().toString());}
}
