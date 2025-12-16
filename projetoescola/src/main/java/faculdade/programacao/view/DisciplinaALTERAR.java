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

import faculdade.programacao.dao.DisciplinaDAO;
import faculdade.programacao.model.Disciplina;

public class DisciplinaALTERAR extends JFrame {
    private JComboBox<Disciplina> cmbDisciplinas;
    private JTextField txtDisciplinaNova;
    private DisciplinaDAO disciplinaDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public DisciplinaALTERAR() {

        this.disciplinaDAO = new DisciplinaDAO();
        this.setTitle("Alteração de Disciplina");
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
        painelPrincipal.add(new JLabel("Disciplina Antiga:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        cmbDisciplinas = new JComboBox<>();
        painelPrincipal.add(cmbDisciplinas, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Nova Disciplina:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtDisciplinaNova = new JTextField();
        painelPrincipal.add(txtDisciplinaNova, gbc);

        botaoSalvar = new JButton("Alterar Disciplina");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> {
            alterarDisciplina();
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
            cmbDisciplinas.removeAllItems();
            
            List<Disciplina> listaDisciplina = disciplinaDAO.listarTudo();

            for (Disciplina d : listaDisciplina) {
                cmbDisciplinas.addItem(d);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados dos combos: " + e.getMessage());
        }
    }


    private void alterarDisciplina() {

        if (txtDisciplinaNova.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o novo nome da disciplina.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            txtDisciplinaNova.requestFocus();
            return;
        }

        Disciplina disciplinaSelecionada = (Disciplina) cmbDisciplinas.getSelectedItem();
        if (disciplinaSelecionada == null) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione uma Disciplina para alterar.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String nomeAntigo = disciplinaSelecionada.getNome_disciplina();
            
            String nomeNovo = txtDisciplinaNova.getText();

            disciplinaDAO.alterar(nomeAntigo, nomeNovo);
            
            limparCampos();
            
            iniciarCombo(); 

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }      
    }


    private void limparCampos() {
        txtDisciplinaNova.setText("");
        cmbDisciplinas.setSelectedIndex(-1);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
            DisciplinaALTERAR tela =  new DisciplinaALTERAR();
            tela.setVisible(true);
        });
    }
}
