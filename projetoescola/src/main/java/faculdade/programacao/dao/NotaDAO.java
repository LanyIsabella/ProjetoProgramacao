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
import faculdade.programacao.model.Nota;

public class NotaDAO {
    Logger logger = LogManager.getLogger(NotaDAO.class.getName());

    public void salvar(Nota nota, int idDiario) {
        String query = "INSERT INTO Nota (nota, id_diario) VALUES (?,?)";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setFloat(1, nota.getNota());
            statement.setInt(2, idDiario);
            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Nota salva com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Nota salva.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Nenhuma nota foi salva.", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao salvar nota: " + e.getMessage());
        }
    }

    public void alterar(Float valorNota, int idDiario) {
        String query = "UPDATE Nota SET nota = ? WHERE id_diario = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setFloat(1, valorNota);
            statement.setInt(2, idDiario);
            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Nota alterada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Nota alterada.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar nota", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao alterar nota: " + e.getMessage());
        }
    }

    public void excluir(int idNota) {
        String query = "DELETE FROM Nota WHERE id_nota = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setInt(1, idNota);
            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Nota deletada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Nota deletada.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir nota", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao excluir nota: " + e.getMessage());
        }
    }

    public Nota buscar(int idNota) {
        String query = "SELECT * FROM Nota WHERE id_nota = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setInt(1, idNota);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Nota nota = new Nota();
                    nota.setId_nota(resultSet.getInt("id_nota"));
                    nota.setNota(resultSet.getFloat("nota"));
                    try {
                        Diario diario = new Diario();
                        diario.setId_diario(resultSet.getInt("id_diario"));
                        nota.setDiario(diario);
                    } catch (Exception ignore) {}
                    logger.info("Nota encontrada.");
                    return nota;
                } else {
                    JOptionPane.showMessageDialog(null, "Nota não encontrada.", "Erro", JOptionPane.ERROR_MESSAGE);
                    logger.info("Nota não encontrada");
                    return null;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar nota", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao buscar nota: " + e.getMessage());
        }
        return null;
    }

    public List<Nota> listarTudo() {
        List<Nota> notas = new ArrayList<>();
        String query = "SELECT * FROM Nota";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Nota nota = new Nota();
                nota.setId_nota(resultSet.getInt("id_nota"));
                nota.setNota(resultSet.getFloat("nota"));
                notas.add(nota);
            }

            if (notas.isEmpty()) {
                logger.info("Nenhuma nota encontrada.");
            } else {
                logger.info("Notas listadas com sucesso.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar notas", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao listar notas: " + e.getMessage());
        }
        return notas;
    }
}
