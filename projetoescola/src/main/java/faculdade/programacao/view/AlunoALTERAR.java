package faculdade.programacao.view;

import java.awt.BorderLayout; 
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import faculdade.programacao.dao.AlunoDAO;
import faculdade.programacao.model.Aluno;

public class AlunoALTERAR extends JFrame {
    private JComboBox<Aluno> cmbAlunos;
    private JTextField txtMatriculaNova;
    private AlunoDAO alunoDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public AlunoALTERAR() {

        this.alunoDAO = new AlunoDAO();
        this.setTitle("Alteração de Matrícula do Aluno");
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
        painelPrincipal.add(new JLabel("Matrícula Antiga:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        cmbAlunos = new JComboBox<>();
        painelPrincipal.add(cmbAlunos, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Nova Matrícula:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtMatriculaNova = new JTextField();
        painelPrincipal.add(txtMatriculaNova, gbc);

        botaoSalvar = new JButton("Alterar Matrícula");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> alterarMatricula());
        botaoCancelar.addActionListener(e -> this.dispose());
        botaoLimpar.addActionListener(e -> limparCampos());

        iniciarCombo();

    }

    private void iniciarCombo() {
        try {
            cmbAlunos.removeAllItems();
            
            List<Aluno> listaAluno = alunoDAO.listarTudo();

            for (Aluno a : listaAluno) {
                cmbAlunos.addItem(a);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados dos combos: " + e.getMessage());
        }
    }

    private void alterarMatricula() {

        if (txtMatriculaNova.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite a nova matrícula.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            txtMatriculaNova.requestFocus();
            return;
        }

        Aluno alunoSelecionado = (Aluno) cmbAlunos.getSelectedItem();
        if (alunoSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione uma Matrícula para alterar.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!alunoDAO.verificarMatricula(txtMatriculaNova.getText())) {
                return;
            }

        try {
            String matriculaAntiga = alunoSelecionado.getMatricula();
            String matriculaNova = txtMatriculaNova.getText();

            alunoDAO.alterar(matriculaAntiga, matriculaNova);
            
            limparCampos();
            iniciarCombo(); 

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }      
    }


    private void limparCampos() {
        txtMatriculaNova.setText("");
        cmbAlunos.setSelectedIndex(-1);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
            AlunoALTERAR tela =  new AlunoALTERAR();
            tela.setVisible(true);
        });
    }
}
