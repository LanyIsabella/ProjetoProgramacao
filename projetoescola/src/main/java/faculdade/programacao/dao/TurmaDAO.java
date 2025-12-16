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
import faculdade.programacao.model.Turma;

public class TurmaDAO {
    Logger logger = LogManager.getLogger(TurmaDAO.class.getName());
    public void salvar(Turma turma) {
        String query = "INSERT INTO Turma (nome_turma) VALUES (?)";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, turma.getNome_turma());
            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Turma salva com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Turma salva.");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Nenhuma Turma foi salva.", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao salvar turma: " + e.getMessage());
        }
    }
    
    public void alterar(String nome_turma_antigo, String nome_turma_novo) {
        String query = "UPDATE Turma SET nome_turma = ? WHERE nome_turma = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {
        
            statement.setString(1, nome_turma_novo);
            statement.setString(2, nome_turma_antigo);

            statement.executeUpdate();
            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Turma alterada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Turma alterada.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar turma", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao alterar turma: " + e.getMessage());
        }
    }

    public void excluir(String nome_turma) {
        String query = "DELETE FROM Turma WHERE nome_turma = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, nome_turma);
            statement.executeUpdate();
            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Turma deletada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Turma deletada.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir turma", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao excluir turma: " + e.getMessage());
        }
    }

    public Turma buscar(String nome_turma) {
        String query = "SELECT * FROM Turma WHERE nome_turma = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, nome_turma);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Turma turma = new Turma();
                    turma.setId_turma(resultSet.getInt("id_turma"));
                    turma.setNome_turma(resultSet.getString("nome_turma"));
                    logger.info("Turma encontrada.");

                    return turma;
                } else {
                    JOptionPane.showMessageDialog(null, "Turma não encontrada.", "Erro", JOptionPane.ERROR_MESSAGE);
                    logger.info("Turma não encontrada");
                    return null;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar turma", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao buscar turma: " + e.getMessage());
        }
        return null;
    }
    public List<Turma> listarTudo() {

        List<Turma> turmas = new ArrayList<>();
        String query = "SELECT * FROM Turma";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Turma turma = new Turma();
                turma.setId_turma(resultSet.getInt("id_turma"));
                turma.setNome_turma(resultSet.getString("nome_turma"));
                turmas.add(turma);
            }
            if (turmas.isEmpty()) {
                logger.info("Nenhuma turma encontrada.");
            } else {
                logger.info("Turmas listadas com sucesso.");
            }
        
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar turma", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao listar turma: " + e.getMessage());
        }
        return turmas;
    }

}
