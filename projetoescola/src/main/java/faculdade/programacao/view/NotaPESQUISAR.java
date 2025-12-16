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

import faculdade.programacao.dao.NotaDAO;
import faculdade.programacao.model.Nota;

public class NotaPESQUISAR extends JFrame {
    
    private JTextField txtIdNota;
    private NotaDAO notaDAO;

    private JButton botaoPesquisar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public NotaPESQUISAR() {
        
        this.notaDAO = new NotaDAO();
        this.setTitle("Pesquisar Nota");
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
        painelPrincipal.add(new JLabel("Id da Nota:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtIdNota = new JTextField();
        painelPrincipal.add(txtIdNota, gbc);

        botaoPesquisar = new JButton("Pesquisar Nota");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoPesquisar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoPesquisar.addActionListener(e -> {
            pesquisarNota();
        });
        
        botaoCancelar.addActionListener(e -> {
            this.dispose();
        });
        
        botaoLimpar.addActionListener(e -> {
            limparCampos();
        });
    }

    private void pesquisarNota() {
        try {
            String texto = txtIdNota.getText().trim();
            if (texto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Digite o ID da nota.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtIdNota.requestFocus();
                return;
            }

            int idNota;
            try {
                idNota = Integer.parseInt(texto);
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Digite um ID numérico.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtIdNota.requestFocus();
                return;
            }

            Nota nota = notaDAO.buscar(idNota);
            if (nota != null) {
                JOptionPane.showMessageDialog(this, "Nota encontrada: ID " + idNota + ", valor " + nota.getNota(), "Resultado da Pesquisa", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao pesquisar nota: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtIdNota.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
            NotaPESQUISAR tela = new NotaPESQUISAR();
            tela.setVisible(true);
        });
    }
}
