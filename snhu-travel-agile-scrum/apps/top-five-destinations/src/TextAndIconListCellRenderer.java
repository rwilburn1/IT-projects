import java.awt.Color;
import java.awt.Component;
import java.awt.Rectangle;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

/**
 * Draws each row of the list as a picture on the left with the destination
 * name, description, and package link on the right.
 *
 * CUSTOMIZATION: the original renderer used the default list colors and a
 * plain focus border. This version applies the SNHU Travel color scheme,
 * alternates the row background so the five destinations are easy to scan,
 * and draws a thin divider under each row.
 */
class TextAndIconListCellRenderer extends JLabel implements ListCellRenderer<TextAndIcon> {

    private static final long serialVersionUID = 1L;

    // SNHU Travel color scheme
    private static final Color ROW_EVEN = new Color(255, 255, 255);
    private static final Color ROW_ODD = new Color(240, 245, 250);
    private static final Color ROW_SELECTED = new Color(0, 94, 138);
    private static final Color TEXT_NORMAL = new Color(28, 38, 48);
    private static final Color TEXT_SELECTED = Color.WHITE;
    private static final Color DIVIDER = new Color(212, 220, 228);

    private static final Border NO_FOCUS_BORDER = new EmptyBorder(1, 1, 1, 1);

    private Border insideBorder;

    public TextAndIconListCellRenderer() {
        this(0, 0, 0, 0);
    }

    public TextAndIconListCellRenderer(int padding) {
        this(padding, padding, padding, padding);
    }

    public TextAndIconListCellRenderer(int topPadding, int rightPadding,
                                       int bottomPadding, int leftPadding) {
        this.insideBorder = BorderFactory.createEmptyBorder(
                topPadding, leftPadding, bottomPadding, rightPadding);
        setOpaque(true);
        setVerticalTextPosition(JLabel.CENTER);
        setHorizontalTextPosition(JLabel.RIGHT);
        setIconTextGap(16); // CUSTOMIZATION: breathing room between picture and text
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends TextAndIcon> list,
                                                  TextAndIcon value, int index,
                                                  boolean isSelected, boolean hasFocus) {
        setText(value.getText());
        setIcon(value.getIcon());

        if (isSelected) {
            setBackground(ROW_SELECTED);
            setForeground(TEXT_SELECTED);
        } else {
            // CUSTOMIZATION: alternating row colors instead of one flat background
            setBackground(index % 2 == 0 ? ROW_EVEN : ROW_ODD);
            setForeground(TEXT_NORMAL);
        }

        // CUSTOMIZATION: a divider line under every row replaces the old focus border
        Border outsideBorder = BorderFactory.createMatteBorder(0, 0, 1, 0, DIVIDER);
        if (!hasFocus) {
            outsideBorder = BorderFactory.createCompoundBorder(outsideBorder, NO_FOCUS_BORDER);
        }
        setBorder(BorderFactory.createCompoundBorder(outsideBorder, insideBorder));

        setComponentOrientation(list.getComponentOrientation());
        setEnabled(list.isEnabled());
        setFont(list.getFont());
        return this;
    }

    // The overrides below are a standard renderer optimization. A renderer is
    // used as a rubber stamp for every row, so repainting and revalidating it
    // individually would waste work.
    @Override
    public void validate() {
    }

    @Override
    public void invalidate() {
    }

    @Override
    public void repaint() {
    }

    @Override
    public void revalidate() {
    }

    @Override
    public void repaint(long tm, int x, int y, int width, int height) {
    }

    @Override
    public void repaint(Rectangle r) {
    }
}
