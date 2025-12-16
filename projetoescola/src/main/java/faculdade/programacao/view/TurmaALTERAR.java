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

import faculdade.programacao.dao.TurmaDAO;
import faculdade.programacao.model.Turma;


public class TurmaALTERAR extends JFrame {
    private JComboBox<Turma> cmbTurmas;
    private JTextField txtTurma;
    private TurmaDAO turmaDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public TurmaALTERAR() {
        
        this.turmaDAO = new TurmaDAO();
        this.setTitle("Alteração de Turma");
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
        painelPrincipal.add(new JLabel("Turma Antiga:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        cmbTurmas = new JComboBox<>();
        painelPrincipal.add(cmbTurmas, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Nova Turma:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtTurma = new JTextField();
        painelPrincipal.add(txtTurma, gbc);

        
        botaoSalvar = new JButton("Alterar Turma");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> {
            alterarTurma();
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
            cmbTurmas.removeAllItems();
            
            List<Turma> listaTurma = turmaDAO.listarTudo();

            for (Turma t : listaTurma) {
                cmbTurmas.addItem(t);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados dos combos: " + e.getMessage());
        }
    }


    private void alterarTurma() {

        if (txtTurma.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o novo nome da turma.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            txtTurma.requestFocus();
            return;
        }

        Turma turmaSelecionada = (Turma) cmbTurmas.getSelectedItem();
        if (turmaSelecionada == null) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione uma Turma para alterar.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String nomeAntigo = turmaSelecionada.getNome_turma();
            
            String nomeNovo = txtTurma.getText();

            turmaDAO.alterar(nomeAntigo, nomeNovo);
            
            limparCampos();
            
            iniciarCombo(); 

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }      
    }


    private void limparCampos() {
        txtTurma.setText("");
        cmbTurmas.setSelectedIndex(-1);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
        TurmaALTERAR tela =  new TurmaALTERAR();
        tela.setVisible(true);
        });
    }
}
