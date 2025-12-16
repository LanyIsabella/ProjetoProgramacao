package faculdade.programacao.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JOptionPane;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import faculdade.programacao.model.Conectar;
import faculdade.programacao.model.Pessoa;

public class PessoaDAO {
    Logger logger = LogManager.getLogger(PessoaDAO.class.getName());
    public boolean salvar(Pessoa pessoa) {
        String query = "INSERT INTO Pessoa (nome, endereco, telefone, email) VALUES (?,?,?,?)";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, pessoa.getNome());
            statement.setString(2, pessoa.getEndereco());
            statement.setString(3, pessoa.getTelefone());
            statement.setString(4, pessoa.getEmail());
            statement.executeUpdate();
            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Pessoa salva com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Pessoa salva.");
                return true;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Nenhuma pessoa foi salva.", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao salvar pessoa: " + e.getMessage());
        }
        return false;
    }
    

    public Pessoa pegarIDPessoa(String email_pessoa) {
        String query = "SELECT * FROM Pessoa WHERE email = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, email_pessoa);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Pessoa pessoa = new Pessoa();
                    pessoa.setId_pessoa(resultSet.getInt("id_pessoa"));
                    logger.info("Pessoa encontrada.");

                    return pessoa;
                } else {
                    logger.info("Pessoa não encontrada");
                    return null;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar pessoa", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao buscar pessoa: " + e.getMessage());
        }
        return null;
    }
}
