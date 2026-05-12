package gui.card;

import javax.swing.Icon;

public class ModelCard {

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getValues() {
        return values;
    }

    public void setValues(String values) {
        this.values = values;
    }

    public Icon getIcon() {
        return icon;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }

    public ModelCard(String title, String values, Icon icon) {
        this.title = title;
        this.values = values;
        this.icon = icon;
    }

    public ModelCard() {
    }

    private String title;
    private String values;
    private Icon icon;
}
