package faculdade.programacao;

import javax.swing.SwingUtilities;

import faculdade.programacao.view.TelaPrincipal;

public class Main {
    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
               new TelaPrincipal();
            }
        });
    }
}