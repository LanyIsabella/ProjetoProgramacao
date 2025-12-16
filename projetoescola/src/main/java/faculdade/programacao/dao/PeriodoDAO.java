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
import faculdade.programacao.model.Periodo;

public class PeriodoDAO {
    Logger logger = LogManager.getLogger(PeriodoDAO.class.getName());

    public void salvar(Periodo periodo) {
        String query = "INSERT INTO Periodo (nome_periodo) VALUES (?)";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
             PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, periodo.getNome_periodo());
            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Período salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Período salvo.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Nenhum período foi salvo.", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao salvar período: " + e.getMessage());
        }
    }

    public void alterar(String nome_periodo_antigo, String nome_periodo_novo) {
        String query = "UPDATE Periodo SET nome_periodo = ? WHERE nome_periodo = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
             PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, nome_periodo_novo);
            statement.setString(2, nome_periodo_antigo);

            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Período alterado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Período alterado.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar período", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao alterar período: " + e.getMessage());
        }
    }

    public void excluir(String nome_periodo) {
        String query = "DELETE FROM Periodo WHERE nome_periodo = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
             PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, nome_periodo);
            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Período deletado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Período deletado.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir período", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao excluir período: " + e.getMessage());
        }
    }

    public Periodo buscar(String nome_periodo) {
        String query = "SELECT * FROM Periodo WHERE nome_periodo = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
             PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, nome_periodo);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Periodo periodo = new Periodo();
                    periodo.setId_periodo(resultSet.getInt("id_periodo"));
                    periodo.setNome_periodo(resultSet.getString("nome_periodo"));
                    logger.info("Período encontrado.");
                    return periodo;
                } else {
                    JOptionPane.showMessageDialog(null, "Período não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                    logger.info("Período não encontrado");
                    return null;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar período", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao buscar período: " + e.getMessage());
        }
        return null;
    }

    public List<Periodo> listarTudo() {
        List<Periodo> periodos = new ArrayList<>();
        String query = "SELECT * FROM Periodo";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
             PreparedStatement statement = conexao.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Periodo periodo = new Periodo();
                periodo.setId_periodo(resultSet.getInt("id_periodo"));
                periodo.setNome_periodo(resultSet.getString("nome_periodo"));
                periodos.add(periodo);
            }

            if (periodos.isEmpty()) {
                logger.info("Nenhum período encontrado.");
            } else {
                logger.info("Períodos listados com sucesso.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar períodos", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao listar período: " + e.getMessage());
        }
        return periodos;
    }
}
