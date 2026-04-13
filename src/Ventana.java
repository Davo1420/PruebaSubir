import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTextField txtTitulo;
    private JButton PUSHButton;
    private JButton POPButton;
    private JButton PEAKButton;
    private JButton SHOWALLButton;
    private JTextArea textArea1;
    private JTextArea textArea2;
    private JLabel txtMensaje;
    Pila pila1= new Pila();

    public Ventana() {
        PUSHButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String titulo=txtTitulo.getText();
                String mensaje=txtMensaje.getText();
                Publicacion obj=new Publicacion(titulo,mensaje);
                pila1.push(obj);
                JOptionPane.showMessageDialog(null,"Se agrego correctamente");

            }
        });
        POPButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Publicacion eliminado = pila1.pop();
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }

            }
        });
    }
    public static void main(String[]args){
        JFrame frame= new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);


        ;
    }
}
