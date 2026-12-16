package app.ui.commands;

public interface ParamCommand<T> {
    void execute(T argument);
}