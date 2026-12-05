package trabalhopratico.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Compromisso {

    public static final String PENDENTE = "Pendente";
    public static final String CONCLUIDO = "Concluído";

    private int codigo;
    private String nome;
    private String descricao;
    private LocalDate data;
    private LocalTime horario;
    private String nomeContato;
    private String telefone;
    private String situacao = PENDENTE;

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public LocalTime getHorario() { return horario; }
    public void setHorario(LocalTime horario) { this.horario = horario; }
    public String getNomeContato() { return nomeContato; }
    public void setNomeContato(String nomeContato) { this.nomeContato = nomeContato; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }

    public boolean isConcluido() {
        return CONCLUIDO.equals(situacao);
    }
    
    public boolean isAtrasado() {
        return PENDENTE.equals(situacao) && data != null && horario != null
                && LocalDateTime.of(data, horario).isBefore(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return "Compromisso[" + codigo + ", " + nome + ", " + data + " " + horario + ", " + situacao + "]";
    }
}
