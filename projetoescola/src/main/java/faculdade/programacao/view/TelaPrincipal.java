package faculdade.programacao.view;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.Box;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        this.setTitle("Sistema de Gerenciamento de Diários Escolares");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 600);
        this.setLocationRelativeTo(null);

        criarMenu();

        criarConteudoPrincipal();

        setVisible(true);
    }

    private void criarMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuTurma = new JMenu("Turma");
        JMenuItem itemCadTurma = new JMenuItem("Cadastrar Turma");
        JMenuItem itemAltTurma = new JMenuItem("Alterar Turma");
        JMenuItem itemPesqTurma = new JMenuItem("Pesquisar Turma");
        JMenuItem itemExcTurma = new JMenuItem("Excluir Turma");

        itemCadTurma.addActionListener(e -> new TurmaCADASTRAR().setVisible(true));
        itemAltTurma.addActionListener(e -> new TurmaALTERAR().setVisible(true));
        itemPesqTurma.addActionListener(e -> new TurmaPESQUISAR().setVisible(true));
        itemExcTurma.addActionListener(e -> new TurmaDELETAR().setVisible(true));
        
        menuTurma.add(itemCadTurma);
        menuTurma.add(itemAltTurma);
        menuTurma.add(itemPesqTurma);
        menuTurma.add(itemExcTurma);


        JMenu menuProfessor = new JMenu("Professor");
        JMenuItem itemCadProf = new JMenuItem("Cadastrar Professor");
        JMenuItem itemAltProf = new JMenuItem("Alterar Professor");
        JMenuItem itemPesProf = new JMenuItem("Pesquisar Professor");
        JMenuItem itemExcProf = new JMenuItem("Excluir Professor");

        itemCadProf.addActionListener(e -> new ProfessorCADASTRAR().setVisible(true));
        itemAltProf.addActionListener(e -> new ProfessorALTERAR().setVisible(true));
        itemPesProf.addActionListener(e -> new ProfessorPESQUISAR().setVisible(true));
        itemExcProf.addActionListener(e -> new ProfessorDELETAR().setVisible(true));

        menuProfessor.add(itemCadProf);
        menuProfessor.add(itemAltProf);
        menuProfessor.add(itemPesProf);
        menuProfessor.add(itemExcProf);
        

        JMenu menuDisciplina = new JMenu("Disciplina");
        JMenuItem itemCadDisciplina = new JMenuItem("Cadastrar Disciplina");
        JMenuItem itemAltDisciplina = new JMenuItem("Alterar Disciplina");
        JMenuItem itemPesqDisciplina = new JMenuItem("Pesquisar Disciplina");
        JMenuItem itemExcDisciplina = new JMenuItem("Excluir Disciplina");
        itemCadDisciplina.addActionListener(e -> new DisciplinaCADASTRAR().setVisible(true));
        itemAltDisciplina.addActionListener(e -> new DisciplinaALTERAR().setVisible(true));
        itemPesqDisciplina.addActionListener(e -> new DisciplinaPESQUISAR().setVisible(true));
        itemExcDisciplina.addActionListener(e -> new DisciplinaDELETAR().setVisible(true));

        menuDisciplina.add(itemCadDisciplina);
        menuDisciplina.add(itemAltDisciplina);
        menuDisciplina.add(itemPesqDisciplina);
        menuDisciplina.add(itemExcDisciplina);



        JMenu menuAluno = new JMenu("Aluno");
        JMenuItem itemCadAluno = new JMenuItem("Cadastrar Aluno");
        JMenuItem itemAltAluno = new JMenuItem("Alterar Aluno");
        JMenuItem itemPesqAluno = new JMenuItem("Pesquisar Aluno");
        JMenuItem itemExcAluno = new JMenuItem("Excluir Aluno");
        itemCadAluno.addActionListener(e -> new AlunoCADASTRAR().setVisible(true));
        itemAltAluno.addActionListener(e -> new AlunoALTERAR().setVisible(true));
        itemPesqAluno.addActionListener(e -> new AlunoPESQUISAR().setVisible(true));
        itemExcAluno.addActionListener(e -> new AlunoDELETAR().setVisible(true));

        menuAluno.add(itemCadAluno);
        menuAluno.add(itemAltAluno);
        menuAluno.add(itemPesqAluno);
        menuAluno.add(itemExcAluno);



        JMenu menuPeriodo = new JMenu("Período");
        JMenuItem itemCadPeriodo = new JMenuItem("Cadastrar Período");
        JMenuItem itemAltPeriodo = new JMenuItem("Alterar Período");
        JMenuItem itemPesqPeriodo = new JMenuItem("Pesquisar Período");
        JMenuItem itemExcPeriodo = new JMenuItem("Excluir Período");
        itemCadPeriodo.addActionListener(e -> new PeriodoCADASTRAR().setVisible(true));
        itemAltPeriodo.addActionListener(e -> new PeriodoALTERAR().setVisible(true));
        itemPesqPeriodo.addActionListener(e -> new PeriodoPESQUISAR().setVisible(true));
        itemExcPeriodo.addActionListener(e -> new PeriodoDELETAR().setVisible(true));


        menuPeriodo.add(itemCadPeriodo);
        menuPeriodo.add(itemAltPeriodo);
        menuPeriodo.add(itemPesqPeriodo);
        menuPeriodo.add(itemExcPeriodo);


        
        JMenu menuDiario = new JMenu("Diário");
        JMenuItem itemCadDiario = new JMenuItem("Cadastrar Diário");
        JMenuItem itemAltDiario = new JMenuItem("Alterar Diário");
        JMenuItem itemPesqDiario = new JMenuItem("Pesquisar Diário");
        JMenuItem itemExcDiario = new JMenuItem("Excluir Diário");
        JMenuItem itemValNotas = new JMenuItem("Validar Notas");
        itemCadDiario.addActionListener(e -> new DiarioCADASTRAR().setVisible(true));
        itemAltDiario.addActionListener(e -> new DiarioALTERAR().setVisible(true));
        itemPesqDiario.addActionListener(e -> new DiarioPESQUISAR().setVisible(true));
        itemValNotas.addActionListener(e -> new DiarioVALIDARNOTAS().setVisible(true));
        itemExcDiario.addActionListener(e -> new DiarioDELETAR().setVisible(true));

        menuDiario.add(itemCadDiario);
        menuDiario.add(itemAltDiario);
        menuDiario.add(itemPesqDiario);
        menuDiario.add(itemValNotas);
        menuDiario.add(itemExcDiario);




        JMenu menuNota = new JMenu("Nota");
        JMenuItem itemCadNota = new JMenuItem("Cadastrar Nota");
        JMenuItem itemAltNota = new JMenuItem("Alterar Nota");
        JMenuItem itemPesqNota = new JMenuItem("Pesquisar Nota");
        JMenuItem itemExcNota = new JMenuItem("Excluir Nota");
        itemCadNota.addActionListener(e -> new NotaCADASTRAR().setVisible(true));
        itemAltNota.addActionListener(e -> new NotaALTERAR().setVisible(true));
        itemPesqNota.addActionListener(e -> new NotaPESQUISAR().setVisible(true));
        itemExcNota.addActionListener(e -> new NotaDELETAR().setVisible(true));

        menuNota.add(itemCadNota);
        menuNota.add(itemAltNota);
        menuNota.add(itemPesqNota);
        menuNota.add(itemExcNota);




        JMenu menuSistema = new JMenu("Opções");
        JMenuItem itemSair = new JMenuItem("Sair do Sistema");
        itemSair.addActionListener(e -> System.exit(0));
        menuSistema.add(itemSair);


        menuBar.add(menuTurma);
        menuBar.add(menuProfessor);
        menuBar.add(menuDisciplina);
        menuBar.add(menuAluno);
        menuBar.add(menuPeriodo);
        menuBar.add(menuDiario);
        menuBar.add(menuNota);
        
        menuBar.add(Box.createHorizontalGlue()); 
        menuBar.add(menuSistema);

        setJMenuBar(menuBar);
    }
    


    private void criarConteudoPrincipal() {
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(new BorderLayout());

        JLabel rotuloBoasVindas = new JLabel("Bem-Vindo ao Sistema de Gerenciamento de Diários Escolares", SwingConstants.CENTER);
        rotuloBoasVindas.setFont(new Font("Arial", Font.BOLD, 24));
        painelPrincipal.add(rotuloBoasVindas, BorderLayout.CENTER);

        add(painelPrincipal);
    }


}