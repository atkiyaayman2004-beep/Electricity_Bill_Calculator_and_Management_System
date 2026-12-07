public class Customer {
    private final String owner,id,name,address,meter;
    public Customer(String owner,String id,String name,String address,String meter){this.owner=owner;this.id=id;this.name=name;this.address=address;this.meter=meter;}
    public String getOwner(){return owner;} public String getId(){return id;} public String getName(){return name;} public String getAddress(){return address;} public String getMeter(){return meter;}
    public String toString(){return id+" | "+name+" | "+meter+" | "+address;}
}
