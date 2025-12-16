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

import faculdade.programacao.dao.ProfessorDAO;
import faculdade.programacao.model.Professor;

public class ProfessorALTERAR extends JFrame {
    private JComboBox<Professor> cmbProfessores;
    private JTextField txtProfessor;
    private ProfessorDAO professorDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public ProfessorALTERAR() {

        this.professorDAO = new ProfessorDAO();
        this.setTitle("Alteração de Matrícula");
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
        cmbProfessores = new JComboBox<>();
        painelPrincipal.add(cmbProfessores, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Matrícula Nova:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtProfessor = new JTextField();
        painelPrincipal.add(txtProfessor, gbc);

        
        botaoSalvar = new JButton("Alterar Matrícula");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> {
            alterarMatricula();
        });
        
        botaoCancelar.addActionListener(e -> {
            this.dispose();
        });
        
        botaoLimpar.addActionListener(e -> {
            limparCampos();
        });

        iniciarCombo();

    }

    private void iniciarCombo() {
        try {
            cmbProfessores.removeAllItems();
            
            List<Professor> listaProfessor = professorDAO.listarTudo();

            for (Professor p : listaProfessor) {
                cmbProfessores.addItem(p);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados dos combos: " + e.getMessage());
        }
    }


    private void alterarMatricula() {

        if (txtProfessor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite a nova matrícula.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            txtProfessor.requestFocus();
            return;
        }

        Professor professorSelecionado = (Professor) cmbProfessores.getSelectedItem();
        if (professorSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione uma Matrícula para alterar.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String matriculaAntiga = professorSelecionado.getMatricula();
            
            String matriculaNova = txtProfessor.getText();

            professorDAO.alterar(matriculaAntiga, matriculaNova);
            
            limparCampos();
            
            iniciarCombo(); 

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }      
    }


    private void limparCampos() {
        txtProfessor.setText("");
        cmbProfessores.setSelectedIndex(-1);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
            ProfessorALTERAR tela =  new ProfessorALTERAR();
            tela.setVisible(true);
        });
    }
}