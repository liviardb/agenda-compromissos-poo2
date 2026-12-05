package trabalhopratico.controller;

import java.util.logging.Logger;

public class CommandInvoker {

    private static final Logger logger = Logger.getLogger(CommandInvoker.class.getName());

    public void executar(Command comando) throws Exception {
        logger.fine("Executando comando: " + comando.getNome());
        try {
            comando.execute();
            logger.fine("Comando concluido: " + comando.getNome());
        } catch (Exception ex) {
            logger.severe("Falha no comando " + comando.getNome() + ": " + ex.getMessage());
            throw ex;
        }
    }
}