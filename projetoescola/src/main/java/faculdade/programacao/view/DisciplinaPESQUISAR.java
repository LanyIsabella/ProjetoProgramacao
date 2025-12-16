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

import faculdade.programacao.dao.DisciplinaDAO;
import faculdade.programacao.model.Disciplina;

public class DisciplinaPESQUISAR extends JFrame {
    
    private JTextField txtDisciplina;
    private DisciplinaDAO disciplinaDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public DisciplinaPESQUISAR() {
        
        this.disciplinaDAO = new DisciplinaDAO();
        this.setTitle("Pesquisar Disciplina");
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
        painelPrincipal.add(new JLabel("Disciplina:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtDisciplina = new JTextField();
        painelPrincipal.add(txtDisciplina, gbc);

        botaoSalvar = new JButton("Pesquisar Disciplina");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> {
            pesquisarDisciplina();
        });
        
        botaoCancelar.addActionListener(e -> {
            this.dispose();
        });
        
        botaoLimpar.addActionListener(e -> {
            limparCampos();
        });

    }

    private void pesquisarDisciplina() {

        try {
            if (txtDisciplina.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "O campo Disciplina é obrigatório para pesquisa.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtDisciplina.requestFocus();
                return;
            }
            String disciplina_busca = txtDisciplina.getText().trim();

            Disciplina disciplina = disciplinaDAO.buscar(disciplina_busca);

            if (disciplina != null) {
                JOptionPane.showMessageDialog(this, "Disciplina encontrada: " + disciplina.getNome_disciplina(), "Resultado da Pesquisa", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao pesquisar disciplina: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtDisciplina.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
            DisciplinaPESQUISAR tela =  new DisciplinaPESQUISAR();
            tela.setVisible(true);
        });
    }
}
