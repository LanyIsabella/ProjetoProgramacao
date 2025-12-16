package faculdade.programacao.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import faculdade.programacao.model.Aluno;
import faculdade.programacao.model.Conectar;

public class AlunoDAO {
    Logger logger = LogManager.getLogger(AlunoDAO.class.getName());

    public void salvar(Aluno aluno, int id_pessoa) {
        String query = "INSERT INTO Aluno (matricula, nome_pai, nome_mae, id_pessoa) VALUES (?,?,?,?)";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, aluno.getMatricula());
            statement.setString(2, aluno.getNome_pai());
            statement.setString(3, aluno.getNome_mae());
            statement.setInt(4, id_pessoa);
            statement.executeUpdate();
            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Aluno salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Aluno salvo.");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Nenhum aluno foi salvo.", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao salvar aluno: " + e.getMessage());
        }
    }
    
    public void alterar(String matricula_antiga, String matricula_nova) {
        String query = "UPDATE Aluno SET matricula = ? WHERE matricula = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {
        
            statement.setString(1, matricula_nova);
            statement.setString(2, matricula_antiga);

            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Aluno alterado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Aluno alterado.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar matrícula do aluno", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao alterar matrícula do aluno: " + e.getMessage());
        }
    }

    public void excluir(String matricula) {
        String query = "DELETE FROM Aluno WHERE matricula = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, matricula);
            statement.executeUpdate();

            if (statement.getUpdateCount() > 0) {
                JOptionPane.showMessageDialog(null, "Matrícula do aluno deletada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                logger.info("Matrícula do aluno deletada.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir matrícula do aluno", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao excluir matrícula do aluno: " + e.getMessage());
        }
    }

    public Aluno buscar(String matricula) {
        String query = "SELECT * FROM Aluno WHERE matricula = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, matricula);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Aluno aluno = new Aluno();
                    aluno.setMatricula(resultSet.getString("matricula"));
                    aluno.setNome_pai(resultSet.getString("nome_pai"));
                    aluno.setNome_mae(resultSet.getString("nome_mae"));
                    faculdade.programacao.model.Pessoa pessoa = new faculdade.programacao.model.Pessoa();
                    try { pessoa.setId_pessoa(resultSet.getInt("id_pessoa")); } catch (Exception ignore) {}
                    aluno.setPessoa(pessoa);
                    logger.info("Aluno encontrado.");

                    return aluno;
                } else {
                    JOptionPane.showMessageDialog(null, "Aluno não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                    logger.info("Aluno não encontrado");
                    return null;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar aluno", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao buscar aluno: " + e.getMessage());
        }
        return null;
    }

    public List<Aluno> listarTudo() {

        List<Aluno> alunos = new ArrayList<>();
        String query = "SELECT * FROM Aluno";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Aluno aluno = new Aluno();
                aluno.setMatricula(resultSet.getString("matricula"));
                aluno.setNome_pai(resultSet.getString("nome_pai"));
                aluno.setNome_mae(resultSet.getString("nome_mae"));
                faculdade.programacao.model.Pessoa pessoa = new faculdade.programacao.model.Pessoa();
                try { pessoa.setId_pessoa(resultSet.getInt("id_pessoa")); } catch (Exception ignore) {}
                aluno.setPessoa(pessoa);
                alunos.add(aluno);
            }
            if (alunos.isEmpty()) {
                logger.info("Nenhum aluno encontrado.");
            } else {
                logger.info("Alunos listados com sucesso.");
            }
        
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar alunos", "Erro", JOptionPane.ERROR_MESSAGE);
            logger.error("Erro ao listar aluno: " + e.getMessage());
        }
        return alunos;
    }

    public Aluno pegarIDAluno(String matricula_aluno) {
        String query = "SELECT * FROM Aluno WHERE matricula = ?";

        try (Connection conexao = Conectar.conectar_banco("postgres", "postgres", "1234");
            PreparedStatement statement = conexao.prepareStatement(query)) {

            statement.setString(1, matricula_aluno);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    Aluno aluno = new Aluno();
                    aluno.setId_aluno(resultSet.getInt("id_aluno"));
                    aluno.setMatricula(resultSet.getString("matricula"));
                    logger.info("Aluno encontrado.");
                    return aluno;
                } else {
                    logger.info("Aluno não encontrado");
                    return null;
                }
            }

        } catch (Exception e) {
            logger.error("Erro ao buscar aluno: " + e.getMessage());
        }
        return null;
    }

    public boolean verificarMatricula(String matricula) {
        int contador = 0;
        if (matricula.trim().length() != 10) {
            JOptionPane.showMessageDialog(null, "Matrícula inválida. A matrícula deve conter 10 dígitos.", "Erro", JOptionPane.ERROR_MESSAGE);   
            return false;
        }
        else {
            for (String c : matricula.split("")) {
                if (!c.matches("[0-9]")) {
                    contador++;
                }
            }
            if (contador != 0) {
                JOptionPane.showMessageDialog(null, "Matrícula inválida. A matrícula deve conter apenas números.", "Erro", JOptionPane.ERROR_MESSAGE);
                return false;
            } else {
                JOptionPane.showMessageDialog(null, "Matrícula válida.", "Validação", JOptionPane.INFORMATION_MESSAGE);
                return true;
            }
        }
    }
}
