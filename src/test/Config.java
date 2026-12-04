package test;

import test.ui.UiOption;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class Config {

    public static final UiOption UI_TYPE = UiOption.CLI;
    public static final Color BACKGROUND_COLOR = Color.pink;
    public static final Color FOREGROUND_COLOR = Color.cyan;
    public static final Font MEDIUM_FONT = new Font("Arial", Font.BOLD, 30);
    public static final Color BORDER_COLOR = new Color(75, 82, 92);
    public static final Border BORDER =
            BorderFactory.createLineBorder(BORDER_COLOR, 2, true);
}