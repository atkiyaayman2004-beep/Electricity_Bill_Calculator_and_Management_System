import java.util.*;
public class Bill_History extends Feature {
    public Bill_History(FileManager f){super(f);}public String getName(){return "Bill History";}
    public List<Electricity_Bill> history(User u,String cid){return history(u,cid,0,0);}
    public List<Electricity_Bill> history(User u,String cid,int month,int year){List<Electricity_Bill>a=new ArrayList<>();for(String[]r:files.read("electricity_bills.txt",12))if(r[0].equals(u.getUsername())&&(cid==null||cid.isBlank()||r[1].equalsIgnoreCase(cid)))try{int rm=Integer.parseInt(r[2]),ry=Integer.parseInt(r[3]);if((month==0||month==rm)&&(year==0||year==ry))a.add(View_Bill_Details.from(r));}catch(Exception ignored){}a.sort(Comparator.comparingInt(Electricity_Bill::getYear).thenComparingInt(b->monthNum(b.getMonth())));return a;}private int monthNum(String m){return java.util.Arrays.asList(new java.text.DateFormatSymbols().getMonths()).indexOf(m)+1;}
}
