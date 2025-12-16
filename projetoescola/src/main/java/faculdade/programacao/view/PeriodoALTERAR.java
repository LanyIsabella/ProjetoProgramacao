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

import faculdade.programacao.dao.PeriodoDAO;
import faculdade.programacao.model.Periodo;

public class PeriodoALTERAR extends JFrame {
    private JComboBox<Periodo> cmbPeriodos;
    private JTextField txtPeriodoNovo;
    private PeriodoDAO periodoDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public PeriodoALTERAR() {
        
        this.periodoDAO = new PeriodoDAO();
        this.setTitle("Alteração de Período");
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
        painelPrincipal.add(new JLabel("Período Antigo:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        cmbPeriodos = new JComboBox<>();
        painelPrincipal.add(cmbPeriodos, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Novo Período:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtPeriodoNovo = new JTextField();
        painelPrincipal.add(txtPeriodoNovo, gbc);

        botaoSalvar = new JButton("Alterar Período");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> {
            alterarPeriodo();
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
            cmbPeriodos.removeAllItems();
            
            List<Periodo> listaPeriodo = periodoDAO.listarTudo();

            for (Periodo p : listaPeriodo) {
                cmbPeriodos.addItem(p);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados dos combos: " + e.getMessage());
        }
    }


    private void alterarPeriodo() {

        if (txtPeriodoNovo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o novo nome do período.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            txtPeriodoNovo.requestFocus();
            return;
        }

        Periodo periodoSelecionado = (Periodo) cmbPeriodos.getSelectedItem();
        if (periodoSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione um Período para alterar.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String nomeAntigo = periodoSelecionado.getNome_periodo();
            
            String nomeNovo = txtPeriodoNovo.getText();

            periodoDAO.alterar(nomeAntigo, nomeNovo);
            
            limparCampos();
            
            iniciarCombo(); 

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }      
    }


    private void limparCampos() {
        txtPeriodoNovo.setText("");
        cmbPeriodos.setSelectedIndex(-1);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
            PeriodoALTERAR tela =  new PeriodoALTERAR();
            tela.setVisible(true);
        });
    }
}
