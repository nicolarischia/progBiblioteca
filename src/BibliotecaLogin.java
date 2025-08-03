import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BibliotecaLogin extends JFrame{
    private JButton ENTRAButton;
    private JTextField textField1;
    private JTextField textField2;
    private JPanel panelLogin;

    public BibliotecaLogin(){
        setTitle("LOGIN");
        setContentPane(panelLogin);
        setVisible(true);
        setSize(500,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //visualizza la finestra al centro dello schermo
        setLocationRelativeTo(null);

        ENTRAButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (textField1.getText().equals("utente") && textField2.getText().equals("utente")){  //VERIFICA DELLE CREDENZIALI
                    BibliotecaMenu bm1 = new BibliotecaMenu();
                    bm1.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(ENTRAButton,"Le credenziali inserite non sono corrette!");
                }
            }
        });
    }

    public static void main(String[] args) {
        BibliotecaLogin bl = new BibliotecaLogin();
    }
}
