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
import faculdade.programacao.model.Aluno;

public class AlunoPESQUISAR extends JFrame {
    
    private JTextField txtMatricula;
    private AlunoDAO alunoDAO;

    private JButton botaoPesquisar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public AlunoPESQUISAR() {
        this.alunoDAO = new AlunoDAO();
        
        this.setTitle("Pesquisar Aluno");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(1000, 600);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        JPanel painelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Matrícula:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtMatricula = new JTextField();
        painelPrincipal.add(txtMatricula, gbc);
        
        botaoPesquisar = new JButton("Pesquisar Aluno");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoPesquisar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoPesquisar.addActionListener(e -> pesquisarMatricula());
        botaoCancelar.addActionListener(e -> this.dispose());
        botaoLimpar.addActionListener(e -> limparCampos());
    }

    private void pesquisarMatricula() {
        try {
            if (txtMatricula.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Digite uma matrícula.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtMatricula.requestFocus();
                return;
            }

            String matriculaBusca = txtMatricula.getText().trim();
            Aluno aluno = alunoDAO.buscar(matriculaBusca);

            if (aluno != null) {
                JOptionPane.showMessageDialog(this, "Matrícula encontrada: " + aluno.getMatricula(), "Resultado da Pesquisa", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao pesquisar matrícula: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtMatricula.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
            AlunoPESQUISAR tela = new AlunoPESQUISAR();
            tela.setVisible(true);
        });
    }
}
