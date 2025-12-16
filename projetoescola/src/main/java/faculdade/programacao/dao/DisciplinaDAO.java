package faculdade.programacao.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import faculdade.programacao.model.Conectar;
import faculdade.programacao.model.Disciplina;

public class DisciplinaDAO {
    Logger logger = LogManager.getLogger(DisciplinaDAO.class.getName());

    public void salvar(Disciplina disciplina, int id_professor) {
        String query = "INSERT INTO Disciplina (nome_disciplina, id_professor) VALUES (?,?)";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, disciplina.getNome_disciplina());
            statement.setInt(2, id_professor);
            statement.executeUpdate();
            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Disciplina salva com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Disciplina salva.");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Nenhuma disciplina foi salva.", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao salvar disciplina: " + e.getMessage());
        }
    }
    
    public void alterar(String nome_antigo, String nome_novo) {
        String query = "UPDATE Disciplina SET nome_disciplina = ? WHERE nome_disciplina = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {
        
            statement.setString(1, nome_novo);
            statement.setString(2, nome_antigo);

            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Nome da disciplina alterado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Nome da disciplina alterado.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar disciplina", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao alterar disciplina: " + e.getMessage());
        }
    }

    public void excluir(String nome_disciplina) {
        String query = "DELETE FROM Disciplina WHERE nome_disciplina = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, nome_disciplina);
            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Disciplina deletada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Disciplina deletada.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir disciplina", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao excluir disciplina: " + e.getMessage());
        }
    }

    public Disciplina buscar(String nome_disciplina) {
        String query = "SELECT * FROM Disciplina WHERE nome_disciplina = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, nome_disciplina);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Disciplina disciplina = new Disciplina();
                    disciplina.setId_disciplina(resultSet.getInt("id_disciplina"));
                    disciplina.setNome_disciplina(resultSet.getString("nome_disciplina"));
                    logger.info("Disciplina encontrada.");

                    return disciplina;
                } else {
                    JOptionPane.showMessageDialog(null, "Disciplina não encontrada.", "Erro", JOptionPane.ERROR_MESSAGE);
                    logger.info("Disciplina não encontrada");
                    return null;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar disciplina", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao buscar disciplina: " + e.getMessage());
        }
        return null;
    }
    public List<Disciplina> listarTudo() {

        List<Disciplina> disciplinas = new ArrayList<>();
        String query = "SELECT * FROM Disciplina";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Disciplina disciplina = new Disciplina();
                disciplina.setId_disciplina(resultSet.getInt("id_disciplina"));
                disciplina.setNome_disciplina(resultSet.getString("nome_disciplina"));
                disciplinas.add(disciplina);
            }
            if (disciplinas.isEmpty()) {
                logger.info("Nenhuma disciplina encontrada.");
            } else {
                logger.info("Disciplinas listadas com sucesso.");
            }
        
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar disciplinas", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao listar disciplina: " + e.getMessage());
        }
        return disciplinas;
    }
}
