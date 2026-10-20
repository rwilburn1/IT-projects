import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;

/**
 * Builds the window for the Top Five Destination List.
 *
 * Changes made to the template:
 *  - The five placeholder rows were replaced with real destinations, each
 *    with a name, a one-sentence description, and its own picture.
 *  - Each row carries a link to that destination's top-selling package, and
 *    clicking the row opens that link in the user's browser.
 *  - A header banner, a footer with my name, and a custom color scheme were
 *    added to make the control more complete.
 */
class TopDestinationListFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    // SNHU Travel color scheme
    private static final Color BRAND_BLUE = new Color(0, 94, 138);
    private static final Color BRAND_LIGHT = new Color(240, 245, 250);
    private static final Color FOOTER_GRAY = new Color(90, 100, 110);

    private DefaultListModel<TextAndIcon> listModel;
    private JList<TextAndIcon> list;

    public TopDestinationListFrame() {
        super("Top Five Destination List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 780);

        listModel = new DefaultListModel<TextAndIcon>();

        // ------------------------------------------------------------------
        // The top five destinations, ordered from most popular to fifth-most
        // popular. Each entry has a name, a short description, a picture, and
        // a link to that destination's top-selling travel package.
        // ------------------------------------------------------------------
        addDestination(1, "Banff National Park, Canada",
                "Turquoise glacier lakes and the Canadian Rockies sit within a short drive of each other.",
                "banff.jpg",
                "https://www.snhutravel.example.com/packages/banff-rockies-explorer");

        addDestination(2, "Santorini, Greece",
                "Whitewashed villages on volcanic cliffs give this island the most photographed sunsets in the Aegean.",
                "santorini.jpg",
                "https://www.snhutravel.example.com/packages/santorini-caldera-escape");

        addDestination(3, "Kyoto, Japan",
                "More than a thousand temples and shrines make Kyoto the center of traditional Japanese culture.",
                "kyoto.jpg",
                "https://www.snhutravel.example.com/packages/kyoto-temples-and-gardens");

        addDestination(4, "Reykjavik, Iceland",
                "Northern lights, geothermal lagoons, and volcanic coastline are all within reach of the capital.",
                "iceland.jpg",
                "https://www.snhutravel.example.com/packages/iceland-northern-lights");

        addDestination(5, "Galapagos Islands, Ecuador",
                "Protected islands where giant tortoises and sea lions live close enough to watch from the beach.",
                "galapagos.jpg",
                "https://www.snhutravel.example.com/packages/galapagos-eco-voyage");

        // ------------------------------------------------------------------
        // The list itself
        // ------------------------------------------------------------------
        list = new JList<TextAndIcon>(listModel);
        list.setCellRenderer(new TextAndIconListCellRenderer(10, 14, 10, 14));
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setBackground(Color.WHITE);
        list.setFont(new Font("SansSerif", Font.PLAIN, 13));

        // CUSTOMIZATION: clicking a destination opens its top-selling package.
        list.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        list.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int index = list.locationToIndex(e.getPoint());
                if (index >= 0) {
                    openPackageLink(listModel.getElementAt(index));
                }
            }
        });

        // CUSTOMIZATION: vertical scrolling only, so long descriptions wrap
        // instead of pushing the list sideways.
        JScrollPane scrollPane = new JScrollPane(list,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        getContentPane().setBackground(Color.WHITE);
        getContentPane().add(buildHeader(), BorderLayout.NORTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        getContentPane().add(buildFooter(), BorderLayout.SOUTH);
    }

    /**
     * CUSTOMIZATION: a banner across the top of the window that names the
     * control and tells the user what to do with it.
     */
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BRAND_BLUE);
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel title = new JLabel("SNHU Travel: Top Five Destinations");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Ranked most popular to fifth-most popular. "
                + "Select a destination to open its top-selling travel package.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(BRAND_LIGHT);
        subtitle.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));

        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        return header;
    }

    /**
     * CUSTOMIZATION: a footer label carrying my name, as required by the
     * assignment directions.
     */
    private JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(BRAND_LIGHT);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel nameLabel = new JLabel("Created by Robert Wilburn");
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        nameLabel.setForeground(FOOTER_GRAY);

        JLabel courseLabel = new JLabel("CS 250: Software Development Lifecycle");
        courseLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        courseLabel.setForeground(FOOTER_GRAY);
        courseLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        footer.add(nameLabel, BorderLayout.WEST);
        footer.add(courseLabel, BorderLayout.EAST);
        return footer;
    }

    /**
     * Builds one row of the list. The text is formatted with HTML so the
     * destination name, the one-sentence description, and the package link
     * can each be styled differently inside a single label.
     */
    private void addDestination(int rank, String name, String description,
                                String imageFile, String packageUrl) {
        String html = "<html>"
                + "<div style='width:470px;'>"
                + "<span style='font-size:14pt;'><b>" + rank + ". " + name + "</b></span><br>"
                + "<span style='font-size:10pt;'>" + description + "</span><br><br>"
                + "<span style='font-size:10pt;'><u>View the top-selling package for "
                + name + "</u></span>"
                + "</div></html>";

        addDestinationNameAndPicture(html, loadIcon(imageFile), packageUrl);
    }

    /**
     * Loads a destination picture from the resources folder. If the file is
     * missing the row still displays without an image instead of crashing.
     */
    private ImageIcon loadIcon(String imageFile) {
        java.net.URL location = getClass().getResource("/resources/" + imageFile);
        if (location == null) {
            System.out.println("Image not found: /resources/" + imageFile);
            return null;
        }
        return new ImageIcon(location);
    }

    /**
     * Opens the selected destination's top-selling package in the default
     * browser. Any failure is reported to the console so the window stays up.
     */
    private void openPackageLink(TextAndIcon destination) {
        String url = destination.getPackageUrl();
        if (url == null) {
            return;
        }
        try {
            if (Desktop.isDesktopSupported()
                    && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(url));
            } else {
                System.out.println("Browsing is not supported here. Link: " + url);
            }
        } catch (Exception e) {
            System.out.println("Could not open the link: " + url);
        }
    }

    /**
     * Adds one item to the list model. This is the original template method,
     * kept in place with the package link added.
     */
    private void addDestinationNameAndPicture(String text, Icon icon, String packageUrl) {
        TextAndIcon tai = new TextAndIcon(text, icon, packageUrl);
        listModel.addElement(tai);
    }
}
