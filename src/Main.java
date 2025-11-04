import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== CADASTRO DE ALUNOS (JDBC/MySQL) ===");
            System.out.println("1 - Inserir");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            String op = sc.nextLine();

            switch (op) {
                case "1":
                    inserir();
                    break;
                case "2":
                    listar();
                    break;
                case "3":
                    atualizar();
                    break;
                case "4":
                    excluir();
                    break;
                case "0":
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida");
                    break;
            }
        }
    }

    // === Funções CRUD ===

    private static void inserir() {
        String nome = lerNome();
        int idade = lerIdade();
        System.out.print("Curso: ");
        String curso = sc.nextLine();

        String sql = "INSERT INTO alunos (nome, idade, curso) VALUES (?, ?, ?)";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.setInt(2, idade);
            ps.setString(3, curso);
            ps.executeUpdate();
            System.out.println("Aluno cadastrado!");
        } catch (SQLException e) {
            System.err.println("Erro ao inserir: " + e.getMessage());
        }
    }

    private static void listar() {
        String sql = "SELECT * FROM alunos";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (!rs.isBeforeFirst()) {
                System.out.println("Nenhum aluno cadastrado");
                return;
            }
            while (rs.next()) {
                Aluno a = new Aluno(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getInt("idade"),
                    rs.getString("curso")
                );
                System.out.println(a);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar: " + e.getMessage());
        }
    }

    private static void atualizar() {
        System.out.print("ID do aluno a atualizar: ");
        int id = lerIdade(); // aqui a idade é só pra forçar número válido
        String nome = lerNome();
        int idade = lerIdade();
        System.out.print("Novo curso: ");
        String curso = sc.nextLine();

        String sql = "UPDATE alunos SET nome=?, idade=?, curso=? WHERE id=?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.setInt(2, idade);
            ps.setString(3, curso);
            ps.setInt(4, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Aluno atualizado!" : "ID não encontrado.");
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    private static void excluir() {
        System.out.print("ID do aluno a excluir: ");
        int id = lerIdade();
        String sql = "DELETE FROM alunos WHERE id=?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Aluno excluído!" : "ID não encontrado.");
        } catch (SQLException e) {
            System.err.println("Erro ao excluir: " + e.getMessage());
        }
    }

    // === Funções de validação ===

    private static String lerNome() {
        while (true) {
            System.out.print("Nome: ");
            String nome = sc.nextLine().trim();
            if (nome.matches("[A-Za-zÀ-ÿ ]+")) { // aceita acento e espaço
                return nome;
            } else {
                System.out.println("Nome inválido! Digite apenas letras.");
            }
        }
    }

    private static int lerIdade() {
        while (true) {
            System.out.print("Idade: ");
            String entrada = sc.nextLine().trim();
            if (entrada.matches("\\d+")) {
                return Integer.parseInt(entrada);
            } else {
                System.out.println("Idade inválida! Digite apenas números.");
            }
        }
    }
}
