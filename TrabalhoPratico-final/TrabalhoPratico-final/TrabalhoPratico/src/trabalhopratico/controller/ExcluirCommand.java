package trabalhopratico.controller;

import trabalhopratico.dao.CompromissoDAO;
import trabalhopratico.model.Compromisso;

public class ExcluirCommand implements Command {

    private final CompromissoDAO dao;
    private final Compromisso compromisso;

    public ExcluirCommand(CompromissoDAO dao, Compromisso compromisso) {
        this.dao = dao;
        this.compromisso = compromisso;
    }

    @Override
    public void execute() throws Exception {
        if (compromisso == null || compromisso.getCodigo() <= 0) {
            throw new IllegalArgumentException("Compromisso inválido para exclusão.");
        }
        dao.excluir(compromisso.getCodigo());
    }

    @Override
    public String getNome() {
        return "Excluir";
    }
}