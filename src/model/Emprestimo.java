package model;
import java.sql.Date;

public class Emprestimo {
    private int id;
    private int usuarioId;
    private int livroId;
    private Date dataEmprestimo;

    public Emprestimo(int usuarioId, int livroId){
        this.usuarioId = usuarioId;
        this.livroId = livroId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
    public int getLivroId() { return livroId; }
    public void setLivroId(int livroId) { this.livroId = livroId; }
    public Date getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(Date dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }
}
