import java.math.BigDecimal;
public class Electricity_Bill {
    private final String owner,customerId,month,date; private final int year; private final long units; private final BigDecimal energy,fixed,service,vat,total;
    public Electricity_Bill(String owner,String customerId,String month,int year,long units,BigDecimal energy,BigDecimal fixed,BigDecimal service,BigDecimal vat,BigDecimal total,String date){this.owner=owner;this.customerId=customerId;this.month=month;this.year=year;this.units=units;this.energy=energy;this.fixed=fixed;this.service=service;this.vat=vat;this.total=total;this.date=date;}
    public String getOwner(){return owner;} public String getCustomerId(){return customerId;} public String getMonth(){return month;} public int getYear(){return year;} public long getUnits(){return units;} public BigDecimal getEnergy(){return energy;} public BigDecimal getFixed(){return fixed;} public BigDecimal getService(){return service;} public BigDecimal getVat(){return vat;} public BigDecimal getTotal(){return total;} public String getDate(){return date;}
    public String toString(){return customerId+" | "+month+" "+year+" | "+units+" units | total "+total+" | "+date;}
}
