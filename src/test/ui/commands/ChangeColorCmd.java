package test.ui.commands;

import java.awt.*;

public class ChangeColorCmd implements Command {
    private final Color color;
    private final Component comp;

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