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

import faculdade.programacao.dao.NotaDAO;
import faculdade.programacao.model.Nota;

public class NotaALTERAR extends JFrame {
    private JComboBox<Integer> cmbNotas;
    private JTextField txtNotaNova;
    private NotaDAO notaDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public NotaALTERAR() {
        
        this.notaDAO = new NotaDAO();
        this.setTitle("Alteração de Nota");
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
        cmbNotas = new JComboBox<>();
        painelPrincipal.add(cmbNotas, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Nova Nota:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtNotaNova = new JTextField();
        painelPrincipal.add(txtNotaNova, gbc);

        botaoSalvar = new JButton("Alterar Nota");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> {
            alterarNota();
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
            cmbNotas.removeAllItems();
            List<Nota> ids = notaDAO.listarTudo();
            for (Nota id : ids) {
                cmbNotas.addItem(id.getId_nota());
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados dos combos: " + e.getMessage());
        }
    }


    private void alterarNota() {

        if (txtNotaNova.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o novo valor da nota.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            txtNotaNova.requestFocus();
            return;
        }

        Integer idNota = (Integer) cmbNotas.getSelectedItem();
        if (idNota == null) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione o ID da Nota.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (Float.parseFloat(txtNotaNova.getText()) < 0 || Float.parseFloat(txtNotaNova.getText()) > 10) {
            JOptionPane.showMessageDialog(this, "A nota deve estar entre 0 e 10.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            txtNotaNova.requestFocus();
            return;
        }

        try {
            float novoValor = Float.parseFloat(txtNotaNova.getText());

            notaDAO.alterar(novoValor, idNota);
            
            limparCampos();
            
            iniciarCombo(); 

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Digite um valor de nota válido (numérico).", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            txtNotaNova.requestFocus();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }      
    }


    private void limparCampos() {
        txtNotaNova.setText("");
        cmbNotas.setSelectedIndex(-1);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
            NotaALTERAR tela =  new NotaALTERAR();
            tela.setVisible(true);
        });
    }
}
