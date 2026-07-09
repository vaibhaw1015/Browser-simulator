import java.util.Stack;

/**
 * Simulates how a browser manages page navigation using two Stacks.
 */
public class BrowserHistory {
    private final Stack<String> backStack;
    private final Stack<String> forwardStack;
    private String currentPage;

    public BrowserHistory() {
        this.backStack = new Stack<>();
        this.forwardStack = new Stack<>();
        this.currentPage = null;
    }

    /**
     * Visits a new page.
     * Pushes the current page to the back stack, sets the new page as current,
     * and clears the forward stack since the forward path becomes invalid.
     */
    public void visitPage(String url) {
        if (currentPage != null) {
            backStack.push(currentPage);
        }
        currentPage = url;
        forwardStack.clear();
    }

    /**
     * Navigates back.
     * Moves the current page to the forward stack and restores the last visited
     * page from the back stack.
     * @return true if successful, false if back history is empty.
     */
    public boolean back() {
        if (backStack.isEmpty()) {
            return false;
        }
        if (currentPage != null) {
            forwardStack.push(currentPage);
        }
        currentPage = backStack.pop();
        return true;
    }

    /**
     * Navigates forward.
     * Moves the current page to the back stack and restores the page from the forward stack.
     * @return true if successful, false if forward history is empty.
     */
    public boolean forward() {
        if (forwardStack.isEmpty()) {
            return false;
        }
        if (currentPage != null) {
            backStack.push(currentPage);
        }
        currentPage = forwardStack.pop();
        return true;
    }

    public String getCurrentPage() {
        return currentPage;
    }

    public Stack<String> getBackStack() {
        return backStack;
    }

    public Stack<String> getForwardStack() {
        return forwardStack;
    }

    /**
     * Utility method to print the status of the current page and history stacks.
     */
    public void printStatus() {
        System.out.println("\nCurrent Page");
        System.out.println("-------------");
        if (currentPage == null) {
            System.out.println("No page visited yet.");
        } else {
            System.out.println(currentPage);
        }

        System.out.println("\nBack History");
        System.out.println("-------------");
        if (backStack.isEmpty()) {
            System.out.println("Empty");
        } else {
            for (String url : backStack) {
                System.out.println(url);
            }
        }

        System.out.println("\nForward History");
        System.out.println("-------------");
        if (forwardStack.isEmpty()) {
            System.out.println("Empty");
        } else {
            for (String url : forwardStack) {
                System.out.println(url);
            }
        }
        System.out.println();
    }
}
