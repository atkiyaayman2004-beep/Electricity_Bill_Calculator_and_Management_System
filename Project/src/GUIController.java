import javax.swing.SwingUtilities;

public class GUIController {
    private final FileManager files = new FileManager();
    private final UserLogin auth = new UserLogin(files);
    private final Customer_Registration customers =
            new Customer_Registration(files);
    private final Enter_Electricity_Usage usage =
            new Enter_Electricity_Usage(files, customers);
    private final Calculate_Electricity_Bill calculate =
            new Calculate_Electricity_Bill(
                    files,
                    usage,
                    new BillCalculator()
            );
    private final View_Bill_Details view = new View_Bill_Details(files);
    private final Search_Customer search =
            new Search_Customer(files, customers);
    private final Bill_History history = new Bill_History(files);
    private final Electricity_Bill_Summary_Report summary =
            new Electricity_Bill_Summary_Report(files);

    public void start() {
        AppTheme.apply();
        SwingUtilities.invokeLater(() -> new LoginFrame(
                auth,
                customers,
                usage,
                calculate,
                view,
                search,
                history,
                summary
        ).setVisible(true));
    }
}
