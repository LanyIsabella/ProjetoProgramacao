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

import faculdade.programacao.dao.DisciplinaDAO;
import faculdade.programacao.dao.ProfessorDAO;
import faculdade.programacao.model.Disciplina;
import faculdade.programacao.model.Professor;

public class DisciplinaCADASTRAR extends JFrame {

    private JTextField txtNomeDisciplina;
    private JComboBox<Professor> cmbProfessores;

    private DisciplinaDAO disciplinaDAO;
    private ProfessorDAO professorDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;

    public DisciplinaCADASTRAR() {

        this.disciplinaDAO = new DisciplinaDAO();
        this.professorDAO = new ProfessorDAO();
        this.setTitle("Cadastro de Disciplina");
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
        txtNomeDisciplina = new JTextField();
        painelPrincipal.add(txtNomeDisciplina, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Professor:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        cmbProfessores = new JComboBox<>();
        painelPrincipal.add(cmbProfessores, gbc);

        botaoSalvar = new JButton("Salvar Disciplina");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);

        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> salvarDisciplina());
        botaoCancelar.addActionListener(e -> this.dispose());
        botaoLimpar.addActionListener(e -> limparCampos());

        iniciarComboProfessores();
    }

    private void iniciarComboProfessores() {
        try {
            cmbProfessores.removeAllItems();
            List<Professor> listaProfessor = professorDAO.listarTudo();
            for (Professor p : listaProfessor) {
                cmbProfessores.addItem(p);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar professores: " + e.getMessage());
        }
    }

    private void salvarDisciplina() {
        try {
            if (txtNomeDisciplina.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "O nome da disciplina é obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                txtNomeDisciplina.requestFocus();
                return;
            }
            Professor professorSelecionado = (Professor) cmbProfessores.getSelectedItem();
            if (professorSelecionado == null) {
                JOptionPane.showMessageDialog(this, "Selecione um Professor.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                cmbProfessores.requestFocus();
                return;
            }

            Professor professorCompleto = professorDAO.pegarIDProfessor(professorSelecionado.getMatricula());
            if (professorCompleto == null) {
                JOptionPane.showMessageDialog(this, "ID do Professor não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Disciplina disciplina = new Disciplina();
            disciplina.setNome_disciplina(txtNomeDisciplina.getText());

            disciplinaDAO.salvar(disciplina, professorCompleto.getId_professor());

            limparCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtNomeDisciplina.setText("");
        cmbProfessores.setSelectedIndex(-1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DisciplinaCADASTRAR tela = new DisciplinaCADASTRAR();
            tela.setVisible(true);
        });
    }
}
