import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class BibliotecaAggiungiLibro extends JFrame {
    private JPanel panelAggiungiLibro;
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JTextField textField4;
    private JTextField textField5;
    private JButton aggiungiButton;


    public BibliotecaAggiungiLibro() {
        setTitle("AGGIUNGI UN NUOVO LIBRO");
        setContentPane(panelAggiungiLibro);
        setVisible(true);
        setSize(400, 400);
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setLocationRelativeTo(null);

        aggiungiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //salvo tutti i campi in input in delle variabili per facilitare il lavoro
                String titolo = textField1.getText();
                String autore = textField2.getText();
                String isbn = textField3.getText();
                String genere = textField4.getText();
                String quantita = textField5.getText();

                //controlli per i campi di input
                if (titolo.isEmpty() || autore.isEmpty() || isbn.isEmpty() || genere.isEmpty() || quantita.isEmpty()) {
                    JOptionPane.showMessageDialog(aggiungiButton, "Inserisci tutti i campi richiesti!");
                    return;
                }

                if (!scorriStringa(isbn)) {
                    JOptionPane.showMessageDialog(aggiungiButton, "ISBN deve essere un numero intero.");
                    return;
                }

                if (!scorriStringa(quantita)) {
                    JOptionPane.showMessageDialog(aggiungiButton, "La Quantità deve essere un numero intero.");
                    return;
                }

                //aggiungo il libro al file di testo
                try (PrintWriter s = new PrintWriter(new FileWriter("libri.txt", true))) {
                    s.println("Titolo: " + titolo + "\nAutore: " + autore + "\nISBN: " + isbn + "\nGenere: " + genere + "\nQuantità: " + quantita + "\n-------------------------");
                    JOptionPane.showMessageDialog(aggiungiButton, "Libro aggiunto con successo!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(aggiungiButton, "Errore nell'aggiunta del Libro");
                }
                dispose();
            }
        });
    }


    private boolean scorriStringa(String str) {  //metodo per scorrere tutta la stringa e per vedere se ci sono caratteri numerici
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

    }
}
