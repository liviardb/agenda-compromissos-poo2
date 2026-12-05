package trabalhopratico.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import trabalhopratico.model.Compromisso;

public class CompromissoDAO {

    private static final Logger logger = Logger.getLogger(CompromissoDAO.class.getName());

    private static final String SELECT = "SELECT codigo, nome, descricao, data, horario, " + "nome_contato, telefone, situacao FROM compromisso ";
    private static final String ORDEM = " ORDER BY data, horario";

    public int inserir(Compromisso c) throws SQLException {
        String sql = "INSERT INTO compromisso (nome, descricao, data, horario, nome_contato, telefone, situacao) "
                + "VALUES (?,?,?,?,?,?,?)";
        logger.fine("INSERT: " + c);
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencher(ps, c);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    c.setCodigo(rs.getInt(1));
                }
            }
        }
        logger.fine("INSERT concluído, código gerado = " + c.getCodigo());
        return c.getCodigo();
    }

    public void atualizar(Compromisso c) throws SQLException {
        String sql = "UPDATE compromisso SET nome=?, descricao=?, data=?, horario=?, "
                + "nome_contato=?, telefone=?, situacao=? WHERE codigo=?";
        logger.fine("UPDATE: " + c);
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            preencher(ps, c);
            ps.setInt(8, c.getCodigo());
            int linhas = ps.executeUpdate();
            logger.fine("UPDATE concluído, linhas afetadas = " + linhas);
        }
    }

    public void excluir(int codigo) throws SQLException {
        logger.fine("DELETE código = " + codigo);
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement("DELETE FROM compromisso WHERE codigo=?")) {
            ps.setInt(1, codigo);
            int linhas = ps.executeUpdate();
            logger.fine("DELETE concluído, linhas afetadas = " + linhas);
        }
    }

    public List<Compromisso> listarTodos() throws SQLException {
        return consultar(SELECT + ORDEM);
    }

    public List<Compromisso> listarPorSituacao(String situacao) throws SQLException {
        return consultar(SELECT + "WHERE situacao = ?" + ORDEM, situacao);
    }

    public List<Compromisso> listarPorData(LocalDate data) throws SQLException {
        return consultar(SELECT + "WHERE data = ?" + ORDEM, data);
    }

    public List<Compromisso> listarAtrasados() throws SQLException {
        LocalDate hoje = LocalDate.now();
        return consultar(SELECT + "WHERE situacao = ? AND (data < ? OR (data = ? AND horario < ?))" + ORDEM,
                Compromisso.PENDENTE, hoje, hoje, LocalTime.now());
    }

    private void preencher(PreparedStatement ps, Compromisso c) throws SQLException {
        ps.setString(1, c.getNome());
        ps.setString(2, c.getDescricao());
        ps.setDate(3, Date.valueOf(c.getData()));
        ps.setTime(4, Time.valueOf(c.getHorario()));
        ps.setString(5, c.getNomeContato());
        ps.setString(6, c.getTelefone());
        ps.setString(7, c.getSituacao());
    }

    private List<Compromisso> consultar(String sql, Object... params) throws SQLException {
        logger.fine("SELECT: " + sql);
        List<Compromisso> lista = new ArrayList<>();
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                Object p = params[i];
                if (p instanceof LocalDate) {
                    p = Date.valueOf((LocalDate) p);
                } else if (p instanceof LocalTime) {
                    p = Time.valueOf((LocalTime) p);
                }
                ps.setObject(i + 1, p);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Compromisso c = new Compromisso();
                    c.setCodigo(rs.getInt("codigo"));
                    c.setNome(rs.getString("nome"));
                    c.setDescricao(rs.getString("descricao"));
                    c.setData(rs.getDate("data").toLocalDate());
                    c.setHorario(rs.getTime("horario").toLocalTime());
                    c.setNomeContato(rs.getString("nome_contato"));
                    c.setTelefone(rs.getString("telefone"));
                    c.setSituacao(rs.getString("situacao"));
                    lista.add(c);
                    logger.finest("Registro lido: " + c);
                }
            }
        }
        logger.fine("SELECT retornou " + lista.size() + " registro(s)");
        return lista;
    }
}