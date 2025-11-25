import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel principal;
    private JTabbedPane tabbedPane1;
    private JList lstTaller;
    private JButton btnOrdenarID;
    private JButton btnOrdenarPrecio;
    private JButton btnOrdenarCilindraje;
    private JButton btnEliminar;
    private JList lstVerificacion;
    private JButton btnVerificarProductos;

    //intanciamos nuestro objeto
    private Taller mitaller = new Taller();
    //Creamos el metodo para llenar el Jlist
    public void llenarJlist(){
        DefaultListModel dlm = new  DefaultListModel<>();
        for (Motocicleta motocicleta:mitaller.getTaller()){
            dlm.addElement(motocicleta);
        }
        lstTaller.setModel(dlm);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public Ventana() {
        llenarJlist();
        btnOrdenarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mitaller.ordenarID();
                llenarJlist();
            }
        });

        btnOrdenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mitaller.ordenarPrecio();
                llenarJlist();
            }
        });


        btnOrdenarCilindraje.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mitaller.ordenarCilindraje();
                llenarJlist();
            }
        });


        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int indice=lstTaller.getSelectedIndex();
                mitaller.getTaller().remove(indice);
                llenarJlist();
            }
        });


        //Verificacion de eliminacion
        btnVerificarProductos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                    DefaultListModel dlm = new  DefaultListModel<>();
                    for (Motocicleta motocicleta:mitaller.getTaller()){
                        dlm.addElement(motocicleta);
                    }
                    lstVerificacion.setModel(dlm);
            }
        });
    }




}
