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
import javax.swing.SwingUtilities;

import faculdade.programacao.dao.NotaDAO;
import faculdade.programacao.model.Nota;

public class NotaDELETAR extends JFrame {

    private JComboBox<Integer> cmbNotas;
    private NotaDAO notaDAO;

    private JButton botaoDeletar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;

    public NotaDELETAR() {
        this.notaDAO = new NotaDAO();
        this.setTitle("Deletar Nota");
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

        botaoDeletar = new JButton("Deletar Nota");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoDeletar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);

        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoDeletar.addActionListener(e -> deletarNota());
        botaoCancelar.addActionListener(e -> this.dispose());
        botaoLimpar.addActionListener(e -> limparCampos());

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
            JOptionPane.showMessageDialog(this, "Erro ao carregar notas: " + e.getMessage());
        }
    }

    private void deletarNota() {
        try {
            Integer idNota = (Integer) cmbNotas.getSelectedItem();
            if (idNota == null) {
                JOptionPane.showMessageDialog(this, "Selecione uma nota para deletar.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            notaDAO.excluir(idNota);

            limparCampos();
            iniciarCombo();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao deletar nota: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        cmbNotas.setSelectedIndex(-1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            NotaDELETAR tela = new NotaDELETAR();
            tela.setVisible(true);
        });
    }
}
