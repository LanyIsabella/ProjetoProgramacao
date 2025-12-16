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

import faculdade.programacao.dao.DiarioDAO;
import faculdade.programacao.dao.NotaDAO;
import faculdade.programacao.model.Diario;
import faculdade.programacao.model.Nota;

public class NotaCADASTRAR extends JFrame {

    private JComboBox<Diario> cmbDiarios;
    private JTextField txtNota;

    private NotaDAO notaDAO;
    private DiarioDAO diarioDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;

    public NotaCADASTRAR() {
        this.notaDAO = new NotaDAO();
        this.diarioDAO = new DiarioDAO();

        this.setTitle("Cadastro de Nota");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(1000, 600);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        JPanel painelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Id do Diário):"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        cmbDiarios = new JComboBox<>();
        painelPrincipal.add(cmbDiarios, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Nota:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        txtNota = new JTextField();
        painelPrincipal.add(txtNota, gbc);

        botaoSalvar = new JButton("Salvar Nota");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);

        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> salvarNota());
        botaoCancelar.addActionListener(e -> this.dispose());
        botaoLimpar.addActionListener(e -> limparCampos());

        iniciarCombo();
    }

    private void iniciarCombo() {
        try {
            cmbDiarios.removeAllItems();
            List<Diario> listaDiarios = diarioDAO.listarTudo();
            for (Diario d : listaDiarios) {
                cmbDiarios.addItem(d);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar diários: " + e.getMessage());
        }
    }

    private void salvarNota() {
        try {
            Diario diarioSelecionado = (Diario) cmbDiarios.getSelectedItem();
            if (diarioSelecionado == null) {
                JOptionPane.showMessageDialog(this, "Selecione um diário.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String textoNota = txtNota.getText().trim();
            if (textoNota.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Digite a nota.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtNota.requestFocus();
                return;
            }

            float valorNota;
            try {
                valorNota = Float.parseFloat(textoNota);
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Digite um valor de nota válido (numérico).", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtNota.requestFocus();
                return;
            }

            if (valorNota < 0 || valorNota > 10) {
                JOptionPane.showMessageDialog(this, "A nota deve estar entre 0 e 10.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtNota.requestFocus();
                return;
            }

            Integer idDiario = diarioSelecionado.getId_diario();
            Nota nota = new Nota();
            nota.setNota(valorNota);

            notaDAO.salvar(nota, idDiario);

            limparCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar nota: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        cmbDiarios.setSelectedIndex(-1);
        txtNota.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            NotaCADASTRAR tela = new NotaCADASTRAR();
            tela.setVisible(true);
        });
    }
}
