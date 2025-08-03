import javax.swing.*;
import javax.swing.text.DefaultCaret;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.AdjustmentEvent;
import java.awt.event.AdjustmentListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class BibliotecaRicercaLibro extends JFrame{
    private JTextField textField1;
    private JButton avviaLaRicercaLibroButton;
    private JPanel panelRicercaLibro;
    private JTextArea risultatiArea;
    private JLabel CERCA;
    private JScrollPane scrollBar2;

    public BibliotecaRicercaLibro(){
        setTitle("RICERCA UN LIBRO");
        setContentPane(panelRicercaLibro);
        setVisible(true);
        setSize(400,400);
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        //visualizza la finestra al centro dello schermo
        setLocationRelativeTo(null);

        //IMPEDISCE ALLA BARRA DI MUOVERSI DA SOLA
        DefaultCaret caret = (DefaultCaret)risultatiArea.getCaret();
        caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE);

        avviaLaRicercaLibroButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ArrayList<String> risultati = cercaLibro(textField1.getText());
                if (!risultati.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    for (String libro : risultati) {
                        sb.append(libro); // Aggiungo il testo allo String Builder
                    }
                    risultatiArea.setText(sb.toString());
                } else {
                    risultatiArea.setText("Nessun risultato trovato");
                }
            }
        });
    }

    private ArrayList<String> cercaLibro(String q) {        //metodo per la ricerca del libro
        ArrayList<String> risultati = new ArrayList<>();     //dichiaro l'array list dove carico i risultati
        try (BufferedReader r = new BufferedReader(new FileReader("libri.txt"))) {  //leggo all'interno del file di testo
            String libro = ""; //dichiaro stringa per il libro
            String l;  //variabile di verifica
            while ((l = r.readLine()) != null) {
                if (l.startsWith("Titolo:") && !libro.isEmpty()) { // Se il libro corrente non è vuoto e inizia con titolo, lo aggiungo ai risultati
                    if (libro.toLowerCase().contains(q.toLowerCase())) {
                        risultati.add(libro); //aggiungo all'aray list il libro
                    }
                    // Resetta il libro
                    libro = "";
                }
                libro += l + "\n"; // Aggiungi la riga al testo del libro
            }
            if (!libro.isEmpty() && libro.toLowerCase().contains(q.toLowerCase())) { // Aggiungo l'ultimo libro, se trovato
                risultati.add(libro);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Errore durante la ricerca del libro", "Errore", JOptionPane.ERROR_MESSAGE);
        }
        return risultati;
    }


    public static void main(String[] args) {

    }
}
