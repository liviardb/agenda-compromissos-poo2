package trabalhopratico.controller;

import trabalhopratico.dao.CompromissoDAO;
import trabalhopratico.model.Compromisso;

public class CadastrarCommand implements Command {

    private final CompromissoDAO dao;
    private final Compromisso compromisso;

    public CadastrarCommand(CompromissoDAO dao, Compromisso compromisso) {
        this.dao = dao;
        this.compromisso = compromisso;
    }

    @Override
    public void execute() throws Exception {
        dao.inserir(compromisso);
    }

    @Override
    public String getNome() {
        return "Cadastrar";
    }
}