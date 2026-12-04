package test;

import test.ui.commands.Command;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Listener implements ActionListener {
    private Command cmd;

    @Override
    public void actionPerformed(ActionEvent e) {
        cmd.execute();
    }

    public Command setAndGetCommand(Command command) {
        this.cmd = command;
        return command;
    }
}