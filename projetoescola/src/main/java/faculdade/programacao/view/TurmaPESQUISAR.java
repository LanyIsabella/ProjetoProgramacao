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

import faculdade.programacao.dao.TurmaDAO;
import faculdade.programacao.model.Turma;

public class TurmaPESQUISAR extends JFrame {
    
    private JTextField txtTurma;
    private TurmaDAO turmaDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;
    
    public TurmaPESQUISAR() {
        
        this.turmaDAO = new TurmaDAO();
        this.setTitle("Pesquisar Turma");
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
        painelPrincipal.add(new JLabel("Turma:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtTurma = new JTextField();
        painelPrincipal.add(txtTurma, gbc);

        
        botaoSalvar = new JButton("Pesquisar Turma");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);
        
        
        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        // Ações dos botões
        botaoSalvar.addActionListener(e -> {
            pesquisarTurma();
        });
        
        // Botão Cancelar (fecha esta janela)
        botaoCancelar.addActionListener(e -> {
            this.dispose();
        });
        
        // Botão Limpar (chama o método limparCampos)
        botaoLimpar.addActionListener(e -> {
            limparCampos();
        });

    }


    private void pesquisarTurma() {

        try {
            if (txtTurma.getText().trim().isEmpty()) {
                 JOptionPane.showMessageDialog(this, "O campo Turma é obrigatório para pesquisa.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                 txtTurma.requestFocus();
                 return;
            }
            String turma_busca = txtTurma.getText().trim();

            Turma turma = turmaDAO.buscar(turma_busca);

            if (turma != null) {
                JOptionPane.showMessageDialog(this, "Turma encontrada: " + turma.getNome_turma(), "Resultado da Pesquisa", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao pesquisar turma: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtTurma.setText("");
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
        TurmaPESQUISAR tela =  new TurmaPESQUISAR();
        tela.setVisible(true);
        });
    }
}