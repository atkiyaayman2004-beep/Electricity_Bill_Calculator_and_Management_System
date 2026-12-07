import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try {
            runApplication();
        } catch (Exception exception) {
            System.err.println(
                    "Application could not start: " + exception.getMessage()
            );
        }
    }

    private static void runApplication() {
        FileManager fileManager = new FileManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            showModeMenu();
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                startConsoleMode(scanner, fileManager);
            } else if (choice.equals("2")) {
                startGuiMode();
                running = false;
            } else if (choice.equals("0")) {
                running = false;
            } else {
                System.out.println("Choose 0, 1 or 2.");
            }
        }
    }

    private static void showModeMenu() {
        System.out.println(
                "Electricity Bill Calculator and Management System\n"
                        + "1. Console mode\n"
                        + "2. GUI mode\n"
                        + "0. Exit"
        );
    }

    private static void startConsoleMode(
            Scanner scanner,
            FileManager fileManager
    ) {
        UserLogin userLogin = new UserLogin(fileManager);
        Customer_Registration customerRegistration =
                new Customer_Registration(fileManager);
        Enter_Electricity_Usage usageEntry =
                new Enter_Electricity_Usage(fileManager, customerRegistration);
        Calculate_Electricity_Bill billCalculation =
                new Calculate_Electricity_Bill(
                        fileManager,
                        usageEntry,
                        new BillCalculator()
                );

        ConsoleMenu consoleMenu = new ConsoleMenu(
                scanner,
                fileManager,
                userLogin,
                customerRegistration,
                usageEntry,
                billCalculation,
                new View_Bill_Details(fileManager),
                new Search_Customer(fileManager, customerRegistration),
                new Bill_History(fileManager),
                new Electricity_Bill_Summary_Report(fileManager)
        );
        consoleMenu.run();
    }

    private static void startGuiMode() {
        new GUIController().start();
    }
}
