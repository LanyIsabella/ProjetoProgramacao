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
import faculdade.programacao.model.Professor;

public class ProfessorDAO {
    Logger logger = LogManager.getLogger(ProfessorDAO.class.getName());

    public void salvar(Professor professor, int id_pessoa) {
        String query = "INSERT INTO Professor (matricula, id_pessoa) VALUES (?,?)";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, professor.getMatricula());
            statement.setInt(2, id_pessoa);
            statement.executeUpdate();
            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Professor salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Professor salvo.");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Nenhum professor foi salvo.", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao salvar professor: " + e.getMessage());
        }
    }
    
    public void alterar(String matricula_antiga, String matricula_nova) {
        String query = "UPDATE Professor SET matricula = ? WHERE matricula = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {
        
            statement.setString(1, matricula_nova);
            statement.setString(2, matricula_antiga);

            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Matrícula do professor alterada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Matrícula do professor alterada.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar matrícula do professor", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao alterar matrícula do professor: " + e.getMessage());
        }
    }

    public void excluir(String matricula) {
        String query = "DELETE FROM Professor WHERE matricula = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, matricula);
            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Matrícula do professor deletada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Matrícula do professor deletada.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir matrícula do professor", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao excluir matrícula do professor: " + e.getMessage());
        }
    }

    public Professor buscar(String matricula) {
        String query = "SELECT * FROM Professor WHERE matricula = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, matricula);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Professor professor = new Professor();
                    professor.setMatricula(resultSet.getString("matricula"));
                    logger.info("Matrícula encontrada.");

                    return professor;
                } else {
                    JOptionPane.showMessageDialog(null, "Matrícula não encontrada.", "Erro", JOptionPane.ERROR_MESSAGE);
                    logger.info("Matrícula não encontrada");
                    return null;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar professor", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao buscar professor: " + e.getMessage());
        }
        return null;
    }
    public List<Professor> listarTudo() {

        List<Professor> professores = new ArrayList<>();
        String query = "SELECT * FROM Professor";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Professor professor = new Professor();
                professor.setMatricula(resultSet.getString("matricula"));
                professores.add(professor);
            }
            if (professores.isEmpty()) {
                logger.info("Nenhum professor encontrado.");
            } else {
                logger.info("Professores listados com sucesso.");
            }
        
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar professores", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao listar professor: " + e.getMessage());
        }
        return professores;
    }

    public Professor pegarIDProfessor(String matricula_professor) {
        String query = "SELECT * FROM Professor WHERE matricula = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, matricula_professor);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    Professor professor = new Professor();
                    professor.setId_professor(resultSet.getInt("id_professor"));
                    professor.setMatricula(resultSet.getString("matricula"));
                    logger.info("Professor encontrado.");
                    return professor;
                } else {
                    logger.info("Professor não encontrado");
                    return null;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar professor", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao buscar professor: " + e.getMessage());
        }
        return null;
    }
}
