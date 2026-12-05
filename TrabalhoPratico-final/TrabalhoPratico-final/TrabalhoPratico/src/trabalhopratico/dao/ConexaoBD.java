package trabalhopratico.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Logger;

public class ConexaoBD {

    private static final Logger logger = Logger.getLogger(ConexaoBD.class.getName());

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/agenda_compromissos";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    private ConexaoBD() { }

    public static Connection getConexao() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC do MySQL não encontrado", e);
        }

        logger.finer("Abrindo conexão JDBC: " + URL);
        Connection con = DriverManager.getConnection(URL, USUARIO, SENHA);
        logger.finest("Conexão aberta com sucesso");
        return con;
    }
}