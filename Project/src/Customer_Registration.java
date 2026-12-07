import java.util.*;
public class Customer_Registration extends Feature {
    public Customer_Registration(FileManager f){super(f);} public String getName(){return "Customer Registration";}
    public synchronized String register(User u,String id,String name,String address,String meter){id=InputValidator.clean(id);name=InputValidator.clean(name);address=InputValidator.clean(address);meter=InputValidator.clean(meter);if(id.isEmpty()||name.isEmpty()||address.isEmpty()||meter.isEmpty())return "All customer fields are required.";for(String[] r:files.read("customers.txt",5))if(r[0].equals(u.getUsername())&&(r[1].equalsIgnoreCase(id)||r[4].equalsIgnoreCase(meter)))return "Customer ID or meter number already exists.";files.add("customers.txt",new String[]{u.getUsername(),id,name,address,meter},5);return "Customer registered.";}
    public List<Customer> list(User u){List<Customer> a=new ArrayList<>();for(String[] r:files.read("customers.txt",5))if(r[0].equals(u.getUsername()))a.add(new Customer(r[0],r[1],r[2],r[3],r[4]));return a;}
    public Customer find(User u,String key){for(Customer c:list(u))if(c.getId().equalsIgnoreCase(key)||c.getMeter().equalsIgnoreCase(key))return c;return null;}
}
