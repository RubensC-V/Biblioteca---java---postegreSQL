package dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Emprestimo;
import util.Conexao;

public class EmprestimoDAO {
    public void registrar(Emprestimo e) {
        String sql = "INSERT INTO emprestimos (usuario_id, livro_id) VALUES (?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, e.getUsuarioId());
            stmt.setInt(2, e.getLivroId());
            stmt.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

     public List<Emprestimo> listar() {
        List<Emprestimo> lista = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos";
        try (Connection conn = Conexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Emprestimo emp = new Emprestimo(rs.getInt("usuario_id"), rs.getInt("livro_id"));
                emp.setId(rs.getInt("id"));
                emp.setDataEmprestimo(rs.getDate("data_emprestimo"));
                lista.add(emp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
