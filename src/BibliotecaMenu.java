import javax.swing.*;
import javax.swing.text.DefaultCaret;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.AdjustmentEvent;
import java.awt.event.AdjustmentListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BibliotecaMenu extends JFrame {
    private JButton AGGIUNGIUNLIBROButton;
    private JPanel panelMenu;
    private JButton CERCALIBROButton;
    private JTextArea listaLibriArea;
    private JScrollPane ScrollBar1;

    public BibliotecaMenu() {
        setTitle("MENU PRINCIPALE");
        setContentPane(panelMenu);
        setVisible(true);
        setSize(800, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //visualizza la finestra al centro dello schermo
        setLocationRelativeTo(null);

        //IMPEDISCE ALLA BARRA DI MUOVERSI DA SOLA
        DefaultCaret caret = (DefaultCaret)listaLibriArea.getCaret();
        caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE);

        AGGIUNGIUNLIBROButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                BibliotecaAggiungiLibro bal = new BibliotecaAggiungiLibro();
                bal.setVisible(true);
            }
        });

        CERCALIBROButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                BibliotecaRicercaLibro brl = new BibliotecaRicercaLibro();
                brl.setVisible(true);
            }
        });

        aggiornaListaLibri();  //AGGIORNA LA LISTA INIZIALMENTE

        Timer timer = new Timer(1000, new ActionListener() { //TIMER SWING PER AGGIORNARE CONTINUAMENTE LA LISTA DEI LIBRI
            @Override                                               //IN MODO DA FAR VEDERE TUTTI I LIBRI ISTANTANEAMENTE SUL FRAME
            public void actionPerformed(ActionEvent e) {
                aggiornaListaLibri();
            }
        });
        timer.start();
    }


    private void aggiornaListaLibri() {  //METODO PER LA VISUALIZZAZIONE DELLA LISTA DEI LIBRI SUL FRAME DEL MENU PRINCIPALE
        StringBuilder sb = new StringBuilder();
        try (BufferedReader r = new BufferedReader(new FileReader("libri.txt"))) {
            String l;
            while ((l = r.readLine()) != null) {
                sb.append(l).append("\n");   // Aggiungo ogni riga del file allo StringBuilder
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Errore durante il caricamento dei libri", "Errore", JOptionPane.ERROR_MESSAGE);
        }
        listaLibriArea.setText(sb.toString()); //scrivo all'interno dell'area di testo
    }




    public static void main(String[] args) {

    }
}