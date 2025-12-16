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

import faculdade.programacao.dao.AlunoDAO;
import faculdade.programacao.dao.DiarioDAO;
import faculdade.programacao.dao.DisciplinaDAO;
import faculdade.programacao.dao.PeriodoDAO;
import faculdade.programacao.dao.TurmaDAO;
import faculdade.programacao.model.Aluno;
import faculdade.programacao.model.Diario;
import faculdade.programacao.model.Disciplina;
import faculdade.programacao.model.Periodo;
import faculdade.programacao.model.Turma;

public class DiarioCADASTRAR extends JFrame {

    private JComboBox<String> cmbStatus;
    private JComboBox<Aluno> cmbAlunos;
    private JComboBox<Disciplina> cmbDisciplinas;
    private JComboBox<Turma> cmbTurmas;
    private JComboBox<Periodo> cmbPeriodos;

    private DiarioDAO diarioDAO;
    private AlunoDAO alunoDAO;
    private DisciplinaDAO disciplinaDAO;
    private TurmaDAO turmaDAO;
    private PeriodoDAO periodoDAO;

    private JButton botaoSalvar;
    private JButton botaoCancelar;
    private JButton botaoLimpar;

    public DiarioCADASTRAR() {

        this.diarioDAO = new DiarioDAO();
        this.alunoDAO = new AlunoDAO();
        this.disciplinaDAO = new DisciplinaDAO();
        this.turmaDAO = new TurmaDAO();
        this.periodoDAO = new PeriodoDAO();

        this.setTitle("Cadastro de Diário");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(1000, 600);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        JPanel painelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        cmbStatus = new JComboBox<>(new String[]{"Ativo", "Inativo"});
        painelPrincipal.add(cmbStatus, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Aluno:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        cmbAlunos = new JComboBox<>();
        painelPrincipal.add(cmbAlunos, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Disciplina:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        cmbDisciplinas = new JComboBox<>();
        painelPrincipal.add(cmbDisciplinas, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Turma:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        cmbTurmas = new JComboBox<>();
        painelPrincipal.add(cmbTurmas, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        painelPrincipal.add(new JLabel("Período:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        cmbPeriodos = new JComboBox<>();
        painelPrincipal.add(cmbPeriodos, gbc);

        botaoSalvar = new JButton("Salvar Diário");
        botaoCancelar = new JButton("Cancelar");
        botaoLimpar = new JButton("Limpar Campos");


        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoCancelar);

        this.add(painelPrincipal, BorderLayout.CENTER);
        this.add(painelBotoes, BorderLayout.SOUTH);

        botaoSalvar.addActionListener(e -> salvarDiario());
        botaoCancelar.addActionListener(e -> this.dispose());
        botaoLimpar.addActionListener(e -> limparCampos());

        iniciarCombos();
    }


    private void iniciarCombos() {
        try {
            cmbAlunos.removeAllItems();
            List<Aluno> listaAluno = alunoDAO.listarTudo();
            for (Aluno a : listaAluno) cmbAlunos.addItem(a);

            cmbDisciplinas.removeAllItems();
            List<Disciplina> listaDisciplina = disciplinaDAO.listarTudo();
            for (Disciplina d : listaDisciplina) cmbDisciplinas.addItem(d);

            cmbTurmas.removeAllItems();
            List<Turma> listaTurma = turmaDAO.listarTudo();
            for (Turma t : listaTurma) cmbTurmas.addItem(t);

            cmbPeriodos.removeAllItems();
            List<Periodo> listaPeriodo = periodoDAO.listarTudo();
            for (Periodo p : listaPeriodo) cmbPeriodos.addItem(p);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + e.getMessage());
        }
    }

    private void salvarDiario() {
        try {
            if (cmbStatus.getSelectedIndex() == -1 ||
                cmbAlunos.getSelectedItem() == null ||
                cmbDisciplinas.getSelectedItem() == null ||
                cmbTurmas.getSelectedItem() == null ||
                cmbPeriodos.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String statusSelecionado = (String) cmbStatus.getSelectedItem();
            boolean status = "Ativo".equals(statusSelecionado);

            Aluno alunoSelecionado = (Aluno) cmbAlunos.getSelectedItem();
            Disciplina disciplinaSelecionada = (Disciplina) cmbDisciplinas.getSelectedItem();
            Turma turmaSelecionada = (Turma) cmbTurmas.getSelectedItem();
            Periodo periodoSelecionado = (Periodo) cmbPeriodos.getSelectedItem();

            Diario diario = new Diario();
            diario.setStatus(status);

            Integer idAluno = alunoDAO.pegarIDAluno(alunoSelecionado.getMatricula()) != null ? alunoDAO.pegarIDAluno(alunoSelecionado.getMatricula()).getId_aluno() : null;
            Integer idDisciplina = null;
            Integer idTurma = null;
            Integer idPeriodo = null;

            try {
                Disciplina dBusca = disciplinaDAO.buscar(disciplinaSelecionada.getNome_disciplina());
                Turma tBusca = turmaDAO.buscar(turmaSelecionada.getNome_turma());
                Periodo pBusca = periodoDAO.buscar(periodoSelecionado.getNome_periodo());
                idDisciplina = dBusca != null ? dBusca.getId_disciplina() : null;
                idTurma = tBusca != null ? tBusca.getId_turma() : null;
                idPeriodo = pBusca != null ? pBusca.getId_periodo() : null;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao obter IDs: " + e.getMessage());
                return;
            }

            if (idAluno == null || idDisciplina == null || idTurma == null || idPeriodo == null) {
                JOptionPane.showMessageDialog(this, "Erro ao recuperar IDs necessários.");
                return;
            }

            diarioDAO.salvar(diario, idAluno, idDisciplina, idTurma, idPeriodo);
            limparCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
    }

    private void limparCampos() {
        cmbStatus.setSelectedIndex(-1);
        cmbAlunos.setSelectedIndex(-1);
        cmbDisciplinas.setSelectedIndex(-1);
        cmbTurmas.setSelectedIndex(-1);
        cmbPeriodos.setSelectedIndex(-1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DiarioCADASTRAR tela = new DiarioCADASTRAR();
            tela.setVisible(true);
        });
    }
}
