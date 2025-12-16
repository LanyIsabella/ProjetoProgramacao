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

import faculdade.programacao.dao.PeriodoDAO;
import faculdade.programacao.model.Periodo;

public class PeriodoPESQUISAR extends JFrame {
    
    private JTextField txtPeriodo;
    private PeriodoDAO periodoDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public PeriodoPESQUISAR() {
        
        this.periodoDAO = new PeriodoDAO();
        this.setTitle("Pesquisar Período");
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
        painelPrincipal.add(new JLabel("Período:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtPeriodo = new JTextField();
        painelPrincipal.add(txtPeriodo, gbc);

        botaoSalvar = new JButton("Pesquisar Período");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> {
            pesquisarPeriodo();
        });
        
        botaoCancelar.addActionListener(e -> {
            this.dispose();
        });
        
        botaoLimpar.addActionListener(e -> {
            limparCampos();
        });

    }

    private void pesquisarPeriodo() {

        try {
            if (txtPeriodo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "O campo Período é obrigatório para pesquisa.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtPeriodo.requestFocus();
                return;
            }
            String periodo_busca = txtPeriodo.getText().trim();

            Periodo periodo = periodoDAO.buscar(periodo_busca);

            if (periodo != null) {
                JOptionPane.showMessageDialog(this, "Período encontrado: " + periodo.getNome_periodo(), "Resultado da Pesquisa", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao pesquisar período: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtPeriodo.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
            PeriodoPESQUISAR tela =  new PeriodoPESQUISAR();
            tela.setVisible(true);
        });
    }
}
