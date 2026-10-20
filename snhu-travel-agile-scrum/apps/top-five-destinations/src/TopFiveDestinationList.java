import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * SNHU Travel - Top Five Destination List
 *
 * User Story 1: As an end user, I want to click a link to view the top five
 * destinations list so that I can see the most popular locations for travel
 * to educate myself on the best places to go.
 *
 * Author: Robert Wilburn
 * Course: CS 250 Software Development Lifecycle
 */
public class TopFiveDestinationList {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // CUSTOMIZATION: use the operating system's look and feel so the
                // window matches the rest of the user's desktop. If it is not
                // available the application still runs with the default styling.
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    System.out.println("System look and feel unavailable, using default.");
                }

                TopDestinationListFrame frame = new TopDestinationListFrame();
                frame.setTitle("SNHU Travel | Top 5 Destination List");
                frame.setLocationRelativeTo(null); // center the window on screen
                frame.setVisible(true);
            }
        });
    }
}
