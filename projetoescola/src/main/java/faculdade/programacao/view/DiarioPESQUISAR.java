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

import faculdade.programacao.dao.DiarioDAO;
import faculdade.programacao.model.Diario;

public class DiarioPESQUISAR extends JFrame {

    private JTextField txtIdDiario;
    private DiarioDAO diarioDAO;

    private JButton botaoPesquisar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;

    public DiarioPESQUISAR() {
        this.diarioDAO = new DiarioDAO();

        this.setTitle("Pesquisar Diário");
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
        txtIdDiario = new JTextField();
        painelPrincipal.add(txtIdDiario, gbc);

        botaoPesquisar = new JButton("Pesquisar Diário");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoPesquisar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);

        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoPesquisar.addActionListener(e -> pesquisarDiario());
        botaoCancelar.addActionListener(e -> this.dispose());
        botaoLimpar.addActionListener(e -> limparCampos());
    }

    private void pesquisarDiario() {

        try {
            if (txtIdDiario.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "O campo ID do Diário é obrigatório para pesquisa.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtIdDiario.requestFocus();
                return;
            }
            String id_diario_busca = txtIdDiario.getText().trim();

            Diario diario = diarioDAO.buscar(Integer.parseInt(id_diario_busca));

            if (diario != null) {
                JOptionPane.showMessageDialog(this, "Diário encontrado: " + diario.toString(), "Resultado da Pesquisa", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao pesquisar diário: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtIdDiario.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DiarioPESQUISAR tela = new DiarioPESQUISAR();
            tela.setVisible(true);
        });
    }
}
