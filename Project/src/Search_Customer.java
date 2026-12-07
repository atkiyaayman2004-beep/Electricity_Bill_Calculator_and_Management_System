import java.util.*;
public class Search_Customer extends Feature {
    private final Customer_Registration service;public Search_Customer(FileManager f,Customer_Registration s){super(f);service=s;}public String getName(){return "Search Customer";}
    public List<Customer> search(User u,String text){String q=text.toLowerCase(Locale.ROOT);List<Customer>a=new ArrayList<>();for(Customer c:service.list(u))if(c.getId().toLowerCase(Locale.ROOT).contains(q)||c.getName().toLowerCase(Locale.ROOT).contains(q)||c.getMeter().toLowerCase(Locale.ROOT).contains(q))a.add(c);return a;}
}
