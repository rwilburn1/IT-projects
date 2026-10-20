import javax.swing.Icon;

/**
 * Holds one row of the destination list: the display text, the destination
 * picture, and the link to that destination's top-selling travel package.
 *
 * CUSTOMIZATION: the original class stored only text and an icon. A
 * packageUrl field was added so each row can carry the embedded link the
 * user story's acceptance criteria call for.
 */
class TextAndIcon {

    private String text;
    private Icon icon;
    private String packageUrl;

    public TextAndIcon(String text, Icon icon) {
        this(text, icon, null);
    }

    public TextAndIcon(String text, Icon icon, String packageUrl) {
        this.text = text;
        this.icon = icon;
        this.packageUrl = packageUrl;
    }

    public String getText() {
        return text;
    }

    public Icon getIcon() {
        return icon;
    }

    public String getPackageUrl() {
        return packageUrl;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }

    public void setPackageUrl(String packageUrl) {
        this.packageUrl = packageUrl;
    }
}
