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

public class DiarioALTERAR extends JFrame {
    private JComboBox<Diario> cmbDiarios;
    private JComboBox<String> cmbStatus;
    private DiarioDAO diarioDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;

    public DiarioALTERAR() {
        this.diarioDAO = new DiarioDAO();
        this.setTitle("Alteração de Diário");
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
        painelPrincipal.add(new JLabel("Diário (id_diario):"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        cmbDiarios = new JComboBox<>();
        painelPrincipal.add(cmbDiarios, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Novo Status:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        cmbStatus = new JComboBox<>(new String[]{"Ativo", "Inativo"});
        painelPrincipal.add(cmbStatus, gbc);

        botaoSalvar = new JButton("Alterar Diário");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);

        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> alterarDiario());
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
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + e.getMessage());
        }
    }

    private void alterarDiario() {
        try {
            Diario diarioSelecionado = (Diario) cmbDiarios.getSelectedItem();
            if (diarioSelecionado == null) {
                JOptionPane.showMessageDialog(this, "Selecione um diário.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String statusSelecionado = (String) cmbStatus.getSelectedItem();
            boolean novoStatus = "Ativo".equals(statusSelecionado);

            Integer id = diarioSelecionado.getId_diario();
            if (id == null) {
                JOptionPane.showMessageDialog(this, "Diário sem ID válido.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            diarioDAO.alterar(novoStatus, id);

            limparCampos();
            iniciarCombo();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao alterar diário: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        cmbDiarios.setSelectedIndex(-1);
        cmbStatus.setSelectedIndex(-1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DiarioALTERAR tela = new DiarioALTERAR();
            tela.setVisible(true);
        });
    }
}
