import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("==============================================");
        System.out.println("      Welcome to Browser History Simulator    ");
        System.out.println("==============================================");

        while (running) {
            System.out.println("========== Browser History ==========");
            System.out.println("1. Visit Page");
            System.out.println("2. Back");
            System.out.println("3. Forward");
            System.out.println("4. Show Current Page");
            System.out.println("5. Show History");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            String input = scanner.nextLine().trim();
            System.out.println(); // Add space for readability

            switch (input) {
                case "1":
                    System.out.print("Enter URL: ");
                    String url = scanner.nextLine().trim();
                    if (url.isEmpty()) {
                        System.out.println("Error: URL cannot be empty.\n");
                        break;
                    }
                    if (browser.getCurrentPage() != null) {
                        System.out.println("Saving \"" + browser.getCurrentPage() + "\" to Back History.");
                    }
                    browser.visitPage(url);
                    System.out.println("Opened: " + url);
                    browser.printStatus();
                    break;

                case "2":
                    String pageToMove = browser.getCurrentPage();
                    if (browser.back()) {
                        System.out.println("Moved \"" + pageToMove + "\" to Forward History.");
                        System.out.println("Opened: " + browser.getCurrentPage());
                        browser.printStatus();
                    } else {
                        System.out.println("Error: Cannot go back. Back history is empty.\n");
                    }
                    break;

                case "3":
                    String currentPage = browser.getCurrentPage();
                    if (browser.forward()) {
                        System.out.println("Moved \"" + currentPage + "\" to Back History.");
                        System.out.println("Opened: " + browser.getCurrentPage());
                        browser.printStatus();
                    } else {
                        System.out.println("Error: Cannot go forward. Forward history is empty.\n");
                    }
                    break;

                case "4":
                    String current = browser.getCurrentPage();
                    System.out.println("Current Page");
                    System.out.println("-------------");
                    if (current == null) {
                        System.out.println("Empty (No page visited yet)\n");
                    } else {
                        System.out.println(current + "\n");
                    }
                    break;

                case "5":
                    browser.printStatus();
                    break;

                case "6":
                    System.out.println("Exiting Browser History Simulator. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please enter a number between 1 and 6.\n");
                    break;
            }
        }
        scanner.close();
    }
}
