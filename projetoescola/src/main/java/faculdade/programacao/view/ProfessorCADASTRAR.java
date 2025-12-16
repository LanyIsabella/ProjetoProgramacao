package faculdade.programacao.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import faculdade.programacao.dao.ProfessorDAO;
import faculdade.programacao.model.Professor;
import faculdade.programacao.dao.PessoaDAO;
import faculdade.programacao.model.Pessoa;

public class ProfessorCADASTRAR extends JFrame {
    private JTextField txtNome;
    private JTextField txtEndereco;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JTextField txtMatricula;

    private ProfessorDAO professorDAO;
    private PessoaDAO pessoaDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;

    public ProfessorCADASTRAR() {

        this.professorDAO = new ProfessorDAO();
        this.pessoaDAO = new PessoaDAO();
        
        this.setTitle("Cadastro de Professor");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(1000, 600);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        JPanel painelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

 
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Nome:"), gbc);

        gbc.gridx = 1; 
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtNome = new JTextField();
        painelPrincipal.add(txtNome, gbc);


        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Endereço:"), gbc);

        gbc.gridx = 1; 
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtEndereco = new JTextField();
        painelPrincipal.add(txtEndereco, gbc);


        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Telefone:"), gbc);

        gbc.gridx = 1; 
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtTelefone = new JTextField();
        painelPrincipal.add(txtTelefone, gbc);


        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1; 
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtEmail = new JTextField();
        painelPrincipal.add(txtEmail, gbc);


        gbc.gridx = 0; gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Matrícula:"), gbc);

        gbc.gridx = 1; 
        gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtMatricula = new JTextField();
        painelPrincipal.add(txtMatricula, gbc);


        botaoSalvar = new JButton("Salvar Professor");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);

        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> salvarProfessor());
        botaoCancelar.addActionListener(e -> this.dispose());
        botaoLimpar.addActionListener(e -> limparCampos());
    }

    private void salvarProfessor() {
        try {
            if (txtNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (txtEndereco.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Endereço obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (txtTelefone.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Telefone obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (txtEmail.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Email obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (txtMatricula.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Matrícula obrigatória.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Pessoa pessoa = new Pessoa();
            pessoa.setNome(txtNome.getText());
            pessoa.setEndereco(txtEndereco.getText());
            pessoa.setTelefone(txtTelefone.getText());
            pessoa.setEmail(txtEmail.getText());

            pessoaDAO.salvar(pessoa);
            
            Pessoa pessoaSalva = pessoaDAO.pegarIDPessoa(pessoa.getEmail());
            
            if (pessoaSalva != null) {
                Professor professor = new Professor();
                professor.setMatricula(txtMatricula.getText());
                
                professorDAO.salvar(professor, pessoaSalva.getId_pessoa());
                
                limparCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao recuperar ID da Pessoa.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtEndereco.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        txtMatricula.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ProfessorCADASTRAR tela = new ProfessorCADASTRAR();
            tela.setVisible(true);
        });
    }
}
