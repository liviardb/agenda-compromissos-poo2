package trabalhopratico.controller;

import trabalhopratico.dao.CompromissoDAO;
import trabalhopratico.model.Compromisso;

public class AlterarCommand implements Command {

    private final CompromissoDAO dao;
    private final Compromisso compromisso;

    public AlterarCommand(CompromissoDAO dao, Compromisso compromisso) {
        this.dao = dao;
        this.compromisso = compromisso;
    }

    @Override
    public void execute() throws Exception {
        dao.atualizar(compromisso);
    }

    @Override
    public String getNome() {
        return "Alterar";
    }
}