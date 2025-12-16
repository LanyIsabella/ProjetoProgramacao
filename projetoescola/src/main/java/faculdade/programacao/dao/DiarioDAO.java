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
import faculdade.programacao.model.Diario;

public class DiarioDAO {

    Logger logger = LogManager.getLogger(DiarioDAO.class.getName());

    public void salvar(Diario diario, int idAluno, int idDisciplina, int idTurma, int idPeriodo) {

        String query = "INSERT INTO Diario (status, id_aluno, id_disciplina, id_turma, id_periodo) VALUES (?,?,?,?,?)";
        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234"); PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setBoolean(1, diario.getStatus());
            statement.setInt(2, idAluno);
            statement.setInt(3, idDisciplina);
            statement.setInt(4, idTurma);
            statement.setInt(5, idPeriodo);
            statement.executeUpdate();
            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Diário salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Diário salvo.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Nenhum diário foi salvo.", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao salvar diário: " + e.getMessage());
        }
    }

    public void alterar(Boolean Status, int idDiario) {
        String query = "UPDATE Diario SET status = ? WHERE id_diario = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234"); PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setBoolean(1, Status);
            statement.setInt(2, idDiario);

            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Diário alterado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Diário alterado.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar diário", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao alterar diário: " + e.getMessage());
        }
    }

    public void excluir(int idDiario) {
        String query = "DELETE FROM Diario WHERE id_diario = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234"); PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setInt(1, idDiario);
            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Diário deletado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Diário deletado.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir diário", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao excluir diário: " + e.getMessage());
        }
    }

    public Diario buscar(int idDiario) {
        String query = "SELECT * FROM Diario WHERE id_diario = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234"); PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setInt(1, idDiario);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Diario diario = new Diario();
                    diario.setId_diario(resultSet.getInt("id_diario"));
                    diario.setStatus(resultSet.getBoolean("status"));
                    logger.info("Diário encontrado.");

                    return diario;
                } else {
                    JOptionPane.showMessageDialog(null, "Diário não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                    logger.info("Diário não encontrado");
                    return null;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar diário", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao buscar diário: " + e.getMessage());
        }
        return null;
    }

    public List<Diario> listarTudo() {

        List<Diario> diarios = new ArrayList<>();
        String query = "SELECT * FROM Diario";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234"); PreparedStatement statement = conexao.prepareStatement(query); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Diario diario = new Diario();
                diario.setId_diario(resultSet.getInt("id_diario"));
                diario.setStatus(resultSet.getBoolean("status"));
                logger.info("Diário encontrado.");
                diarios.add(diario);
            }
            if (diarios.isEmpty()) {
                logger.info("Nenhum diário encontrado.");
            } else {
                logger.info("Diários listados com sucesso.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar diários", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao listar diário: " + e.getMessage());
        }
        return diarios;
    }

    public void validarNotas(int idDiario) {
        String query = "SELECT nota FROM Nota WHERE id_diario = ?";
        float soma = 0;
        int cont = 0;

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
             PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setInt(1, idDiario);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    soma += resultSet.getFloat("nota");
                    cont++;
                }
            }

            if (cont == 0) {
                JOptionPane.showMessageDialog(null, "Nenhuma nota encontrada para o diário informado.", "Erro", JOptionPane.ERROR_MESSAGE);
                logger.info("Nenhuma nota encontrada para o diário " + idDiario);
                return;
            }

            float media = soma / cont;

            if (media >= 6) {
                JOptionPane.showMessageDialog(null, "Aluno Aprovado com média: " + media, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Aluno Reprovado com média: " + media, "Erro", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao validar notas " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao validar notas: " + e.getMessage());
        }
    }
}
