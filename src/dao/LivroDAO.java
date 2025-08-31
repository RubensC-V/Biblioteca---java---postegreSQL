package dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Livro;
import util.Conexao;

public class LivroDAO {
    
    public void inserir(Livro livro){
        String sql = "INSERT INTO livros (titulo, autor, ano) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setInt(3, livro.getAno());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
   

    public List<Livro> listar(){
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT * FROM livros";
        try (Connection conn = Conexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Livro l = new Livro(rs.getString("titulo"), rs.getString("autor"), rs.getInt("ano"));
                l.setId(rs.getInt("id"));
                lista.add(l);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
