package app.ui.commands;

/**
 * A command with a parameter
 * 
 * @param <T> a param of type T
 */
public interface ParamCommand<T> {
    /**
     * Executes a command with an argument
     * 
     * @param argument the argument
     */
    void execute(T argument);
}