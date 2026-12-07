public class Electricity_Usage {
    private final String owner,customerId,month; private final int year; private final long previous,current;
    public Electricity_Usage(String owner,String customerId,String month,int year,long previous,long current){this.owner=owner;this.customerId=customerId;this.month=month;this.year=year;this.previous=previous;this.current=current;}
    public String getOwner(){return owner;} public String getCustomerId(){return customerId;} public String getMonth(){return month;} public int getYear(){return year;} public long getPrevious(){return previous;} public long getCurrent(){return current;} public long getUnits(){return current-previous;}
}
