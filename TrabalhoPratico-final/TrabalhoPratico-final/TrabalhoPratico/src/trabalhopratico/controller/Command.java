package trabalhopratico.controller;

public interface Command {
    void execute() throws Exception;
    String getNome();
}