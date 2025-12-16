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

import faculdade.programacao.dao.AlunoDAO;
import faculdade.programacao.dao.PessoaDAO;
import faculdade.programacao.model.Aluno;
import faculdade.programacao.model.Pessoa;

public class AlunoCADASTRAR extends JFrame {
    private JTextField txtNome;
    private JTextField txtEndereco;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JTextField txtMatricula;
    private JTextField txtNomePai;
    private JTextField txtNomeMae;

    private AlunoDAO alunoDAO;
    private PessoaDAO pessoaDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    private JButton botaoValidar;

    public AlunoCADASTRAR() {
        this.alunoDAO = new AlunoDAO();
        this.pessoaDAO = new PessoaDAO();

        this.setTitle("Cadastro de Aluno");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(1000, 600);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        JPanel painelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtNome = new JTextField();
        painelPrincipal.add(txtNome, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Endereço:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtEndereco = new JTextField();
        painelPrincipal.add(txtEndereco, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Telefone:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtTelefone = new JTextField();
        painelPrincipal.add(txtTelefone, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtEmail = new JTextField();
        painelPrincipal.add(txtEmail, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Matrícula:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtMatricula = new JTextField();
        painelPrincipal.add(txtMatricula, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Nome do Pai:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtNomePai = new JTextField();
        painelPrincipal.add(txtNomePai, gbc);

        gbc.gridx = 0; gbc.gridy = 6; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Nome da Mãe:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtNomeMae = new JTextField();
        painelPrincipal.add(txtNomeMae, gbc);

        botaoSalvar = new JButton("Salvar Aluno");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        botaoValidar = new JButton("Validar Matrícula");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoValidar);
        painelBotoes.add(botaoCancelar);

        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> salvarAluno());
        botaoCancelar.addActionListener(e -> this.dispose());
        botaoLimpar.addActionListener(e -> limparCampos());
        botaoValidar.addActionListener(e -> validarMatricula());
    }
    private void validarMatricula(){
        try {
            if (txtMatricula.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha o campo Matrícula.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            alunoDAO.verificarMatricula(txtMatricula.getText());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao validar matrícula: " + e.getMessage());
        }
    }

    private void salvarAluno() {
        try {
            if (txtNome.getText().trim().isEmpty() || txtEndereco.getText().trim().isEmpty() ||
                txtTelefone.getText().trim().isEmpty() || txtEmail.getText().trim().isEmpty() ||
                txtMatricula.getText().trim().isEmpty() || txtNomePai.getText().trim().isEmpty() ||
                txtNomeMae.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!alunoDAO.verificarMatricula(txtMatricula.getText())) {
                return;
            }

            Pessoa pessoa = new Pessoa();
            pessoa.setNome(txtNome.getText());
            pessoa.setEndereco(txtEndereco.getText());
            pessoa.setTelefone(txtTelefone.getText());
            pessoa.setEmail(txtEmail.getText());
            
            if (!pessoaDAO.salvar(pessoa)) {
                return;
            }
            

            Pessoa pessoaSalva = pessoaDAO.pegarIDPessoa(pessoa.getEmail());
            if (pessoaSalva == null) {
                JOptionPane.showMessageDialog(this, "Erro ao recuperar ID da Pessoa.");
                return;
            }

            Aluno aluno = new Aluno();
            aluno.setMatricula(txtMatricula.getText());
            aluno.setNome_pai(txtNomePai.getText());
            aluno.setNome_mae(txtNomeMae.getText());

            alunoDAO.salvar(aluno, pessoaSalva.getId_pessoa());

            limparCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtEndereco.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        txtMatricula.setText("");
        txtNomePai.setText("");
        txtNomeMae.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AlunoCADASTRAR tela = new AlunoCADASTRAR();
            tela.setVisible(true);
        });
    }
}
