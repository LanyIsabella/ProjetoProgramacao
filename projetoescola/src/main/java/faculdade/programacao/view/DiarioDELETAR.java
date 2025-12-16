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

import faculdade.programacao.dao.DiarioDAO;
import faculdade.programacao.model.Diario;

public class DiarioDELETAR extends JFrame {

    private JComboBox<Diario> cmbDiarios;
    private DiarioDAO diarioDAO;

    private JButton botaoDeletar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;

    public DiarioDELETAR() {
        this.diarioDAO = new DiarioDAO();
        this.setTitle("Deletar Diário");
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
        painelPrincipal.add(new JLabel("ID do Diário:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        cmbDiarios = new JComboBox<>();
        painelPrincipal.add(cmbDiarios, gbc);

        botaoDeletar = new JButton("Deletar Diário");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoDeletar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);

        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoDeletar.addActionListener(e -> deletarDiario());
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

    private void deletarDiario() {
        try {
            Diario diarioSelecionado = (Diario) cmbDiarios.getSelectedItem();
            if (diarioSelecionado == null) {
                JOptionPane.showMessageDialog(this, "Selecione um diário para deletar.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Integer id = diarioSelecionado.getId_diario();

            diarioDAO.excluir(id);
            JOptionPane.showMessageDialog(this, "Diário excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);

            limparCampos();
            iniciarCombo();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao deletar diário: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        cmbDiarios.setSelectedIndex(-1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DiarioDELETAR tela = new DiarioDELETAR();
            tela.setVisible(true);
        });
    }
}
