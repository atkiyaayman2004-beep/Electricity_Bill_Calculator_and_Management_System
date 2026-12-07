import javax.swing.*;
import java.awt.*;
import java.util.*;
public class DashboardFrame extends JPanel {
    private final CardLayout layout = new CardLayout();
    private final JPanel cards = new JPanel(layout);
    private final JFrame frame;
    private final UserLogin auth;
    private final Customer_Registration customers;
    private final Enter_Electricity_Usage usage;
    private final Calculate_Electricity_Bill bills;
    private final View_Bill_Details view;
    private final Search_Customer search;
    private final Bill_History history;
    private final Electricity_Bill_Summary_Report summary;
    private User user;
    private final JLabel welcome = new JLabel("Welcome", SwingConstants.CENTER);

    public DashboardFrame(
            JFrame frame,
            UserLogin auth,
            Customer_Registration customers,
            Enter_Electricity_Usage usage,
            Calculate_Electricity_Bill bills,
            View_Bill_Details view,
            Search_Customer search,
            Bill_History history,
            Electricity_Bill_Summary_Report summary
    ) {
        this.frame = frame;
        this.auth = auth;
        this.customers = customers;
        this.usage = usage;
        this.bills = bills;
        this.view = view;
        this.search = search;
        this.history = history;
        this.summary = summary;

        setLayout(new BorderLayout());
        setBackground(AppTheme.BACKGROUND);

        JPanel home = new JPanel(new BorderLayout(18, 22));
        home.setBorder(BorderFactory.createEmptyBorder(28, 42, 34, 42));
        home.setBackground(AppTheme.BACKGROUND);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 25));
        welcome.setForeground(AppTheme.PRIMARY_DARK);
        welcome.setBorder(BorderFactory.createEmptyBorder(4, 8, 12, 8));
        home.add(welcome, BorderLayout.NORTH);

        java.util.List<Feature> features = java.util.List.of(
                customers, usage, bills, view, search, history, summary
        );
        JPanel menu = new JPanel(new GridLayout(0, 2, 14, 14));
        menu.setOpaque(false);
        for (Feature feature : features) {
            JButton featureButton = new JButton(feature.getName());
            AppTheme.styleButton(featureButton, true);
            featureButton.setHorizontalAlignment(SwingConstants.LEFT);
            menu.add(featureButton);
            featureButton.addActionListener(
                    event -> layout.show(cards, feature.getName())
            );
        }

        JButton logout = new JButton("Logout");
        AppTheme.styleButton(logout, false);
        menu.add(logout);
        logout.addActionListener(event -> {
            auth.logout();
            ((LoginFrame) frame).showLogin();
        });

        home.add(menu, BorderLayout.CENTER);
        cards.add(home, "home");
        for (Feature feature : features) {
            cards.add(featurePage(feature), feature.getName());
        }
        add(cards, BorderLayout.CENTER);
    }
    public void setUser(User u){user=u;welcome.setText("<html><h2>Welcome, "+u.getUsername()+"</h2>Select a feature</html>");layout.show(cards,"home");}
    private JPanel featurePage(Feature feature) {
        String name = feature.getName();
        JPanel page = new JPanel(new BorderLayout(16, 16));
        page.setBorder(BorderFactory.createEmptyBorder(26, 34, 26, 34));
        page.setBackground(AppTheme.BACKGROUND);

        JLabel title = new JLabel(name, SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        title.setForeground(AppTheme.PRIMARY_DARK);
        page.add(title, BorderLayout.NORTH);

        JTextArea output = new JTextArea(12, 60);
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        JScrollPane outputPane = new JScrollPane(output);
        outputPane.setBorder(BorderFactory.createLineBorder(AppTheme.BORDER));
        page.add(outputPane, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        JButton action = new JButton("Open / Run");
        JButton back = new JButton("Back to Dashboard");
        AppTheme.styleButton(action, true);
        AppTheme.styleButton(back, false);
        actions.add(back);
        actions.add(action);
        page.add(actions, BorderLayout.SOUTH);

        back.addActionListener(event -> layout.show(cards, "home"));
        action.addActionListener(event -> {
            try {
                String result = run(feature.getName());
                if (result != null) {
                    output.setText(result);
                }
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(
                        this,
                        exception.getMessage(),
                        "Operation could not be completed",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
        return page;
    }
    private String ask(String label){return JOptionPane.showInputDialog(this,label);}
    private String run(String name){if(user==null||!auth.isAuthenticated())throw new IllegalStateException("Please log in again.");if(name.equals("Customer Registration")){String id=ask("Customer ID");if(id==null)return null;String n=ask("Customer name");if(n==null)return null;String a=ask("Address");if(a==null)return null;String m=ask("Meter number");if(m==null)return null;String status=customers.register(user,id,n,a,m);return status+"\n\n"+String.join("\n",customers.list(user).stream().map(Object::toString).toList());}
        if(name.equals("Enter Electricity Usage")){String id=ask("Customer ID or meter");if(id==null)return null;int month=Integer.parseInt(ask("Billing month (1-12)"));int year=Integer.parseInt(ask("Billing year"));long prev=Long.parseLong(ask("Previous reading")),cur=Long.parseLong(ask("Current reading"));return usage.record(user,id,month,year,prev,cur)+"\n\n"+String.join("\n",usage.list(user).stream().map(x->x.getCustomerId()+" | "+x.getMonth()+" "+x.getYear()+" | "+x.getUnits()+" units").toList());}
        if(name.equals("Calculate Electricity Bill")){String id=ask("Customer ID or meter");if(id==null)return null;int m=Integer.parseInt(ask("Month (1-12)")),y=Integer.parseInt(ask("Year"));Electricity_Bill b=bills.calculate(user,id,m,y);return "Bill generated\nEnergy: "+b.getEnergy()+"\nFixed: "+b.getFixed()+"\nService: "+b.getService()+"\nVAT: "+b.getVat()+"\nTOTAL: "+b.getTotal();}
        if(name.equals("View Bill Details")){String id=ask("Customer ID or meter");if(id==null)return null;return view.receipt(user,id);}
        if(name.equals("Search Customer")){String q=ask("Search ID, customer name or meter");if(q==null)return null;return String.join("\n",search.search(user,q).stream().map(Object::toString).toList());}
        if(name.equals("Bill History")){String q=ask("Customer ID (leave blank for all)");if(q==null)return null;int m=Integer.parseInt(ask("Month 1-12, or 0 for all"));int y=Integer.parseInt(ask("Year, or 0 for all"));return String.join("\n",history.history(user,q,m,y).stream().map(Object::toString).toList());}
        String month=ask("Filter month 1-12, or 0 for all");if(month==null)return null;String year=ask("Filter year, or 0 for all");if(year==null)return null;return summary.report(user,Integer.parseInt(month),Integer.parseInt(year));}
}
