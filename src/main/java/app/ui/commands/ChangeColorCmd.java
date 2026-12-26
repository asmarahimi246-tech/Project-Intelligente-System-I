package app.ui.commands;

import java.awt.Color;
import java.awt.Component;

/**
 * A command to go change the color
 * 
 * TODO:
 */
public class ChangeColorCmd implements Command {
    private final Color color;
    private final Component comp;

    /**
     * Makes a command to go change the color
     * 
     * @param color the color to change to
     * @param comp the component
     */
    public ChangeColorCmd(Color color,
                          Component comp) {
        this.color = color;
        this.comp = comp;
    }

    @Override
    public void execute() {
        comp.setBackground(color);
    }
}