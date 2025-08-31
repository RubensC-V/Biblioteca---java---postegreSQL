import dao.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
import model.Emprestimo;
import model.Livro;
import model.Usuario;
import util.Conexao;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        LivroDAO livroDAO = new LivroDAO();
        EmprestimoDAO emprestimoDAO = new EmprestimoDAO();

        while (true) { 
            System.out.println("\n=== MENU BIBLIOTECA ===");
            System.out.println("1. Cadastrar usuário");
            System.out.println("2. Cadastrar livro");
            System.out.println("3. Fazer empréstimo");
            System.out.println("4. Listar usuários");
            System.out.println("5. Listar livros");
            System.out.println("6. Listar empréstimos");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    usuarioDAO.inserir(new Usuario(nome, email));
                    break;
                case 2:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine();
                    System.out.print("Ano: ");
                    int ano = sc.nextInt();
                    livroDAO.inserir(new Livro(titulo, autor, ano));
                    break;
                case 3:
                    System.out.print("ID Usuário: ");
                    int idUsuario = sc.nextInt();
                    System.out.print("ID Livro: ");
                    int idLivro = sc.nextInt();
                    emprestimoDAO.registrar(new Emprestimo(idUsuario, idLivro));
                    break;
                case 4:
                    String sqlUsuarios = "SELECT COUNT(*) AS total_usuarios FROM usuarios";
                    try (Connection conn = Conexao.getConnection();
                        Statement stmt = conn.createStatement();
                        ResultSet rs = stmt.executeQuery(sqlUsuarios)) {
                        if (rs.next()) {
                            System.out.println("Total de usuários: " + rs.getInt("total_usuarios"));
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;


                case 5:
                    // Contagem de livros cadastrados
                    String sqlLivros = "SELECT COUNT(*) AS total_livros FROM livros";
                    try (Connection conn = Conexao.getConnection();
                        Statement stmt = conn.createStatement();
                        ResultSet rs = stmt.executeQuery(sqlLivros)) {
                        if (rs.next()) {
                            System.out.println("Total de livros: " + rs.getInt("total_livros"));
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;

                case 6:
                    // Quantidade de empréstimos realizados
                    String sqlEmprestimos = "SELECT COUNT(*) AS total_emprestimos FROM emprestimos";
                    try (Connection conn = Conexao.getConnection();
                        Statement stmt = conn.createStatement();
                        ResultSet rs = stmt.executeQuery(sqlEmprestimos)) {
                        if (rs.next()) {
                            System.out.println("Total de empréstimos: " + rs.getInt("total_emprestimos"));
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    sc.close();
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }

    }
}
