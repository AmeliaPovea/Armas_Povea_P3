import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Ventana {
    private JPanel Ventana;
    private JTabbedPane tabbedPane1;
    private JList jlistMostrar;
    private JSpinner spinnerID;
    private JButton btnEditarProducto;
    private JTextField txtNombre;
    private JTextField txtCategoria;
    private JTextField txtCantidad;
    private JList jlistMostarOrdenados;
    private JComboBox cbCategoriaOrdenar;
    private JButton btnOrdenarCantidad;
    private JButton btnOrdenarID;
    private JButton btnBuscarStock;
    private JButton btnBuscarID;
    InventarioProductos inventario = new InventarioProductos();

    public void llenarJlist(){
        DefaultListModel dlm = new DefaultListModel<>();
        for(Producto p: inventario.obtenerLista()){
            dlm.addElement(p);
        }
        jlistMostrar.setModel(dlm);
        jlistMostarOrdenados.setModel(dlm);
    }
    public void llenarJlistEspecial(String categoria){
        DefaultListModel dlm = new DefaultListModel<>();
        for(Producto p: inventario.ordenarListaCantidad(categoria)){
            dlm.addElement(p);
        }
        jlistMostarOrdenados.setModel(dlm);
    }

    public Ventana() {
        llenarJlist();
        SpinnerModel sm = new SpinnerNumberModel(1, 1, 50, 1);
        spinnerID.setModel(sm);


        btnBuscarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Producto> productos = inventario.obtenerLista();
                int buscar = (Integer) spinnerID.getValue();

                Producto p =  inventario.buscarPorID(buscar);

                if(p == null){
                    JOptionPane.showMessageDialog(null, "No se encontró el producto");
                }
                txtCantidad.setText(String.valueOf(p.getCantidad()));
                txtCategoria.setText(p.getCategoria());
                txtNombre.setText(p.getNombre());

            }
        });
        btnOrdenarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenarListaID();
                llenarJlist();
            }
        });

        btnOrdenarCantidad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String categoriaSeleccionada = cbCategoriaOrdenar.getSelectedItem().toString();
                llenarJlistEspecial(categoriaSeleccionada);

            }
        });
        btnBuscarStock.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Producto p = inventario.buscarPorStock();
                JOptionPane.showMessageDialog(null, "El producto con mayor stock es" + p.toString());

            }
        });
        btnEditarProducto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText();
                String categoria = txtCategoria.getText();
                int cantdad = Integer.parseInt(txtCantidad.getText());
                int buscar = (Integer) spinnerID.getValue();

                Producto p = inventario.buscarPorID(buscar);
                p.setCantidad(cantdad);
                p.setCategoria(categoria);
                p.setNombre(nombre);

                JOptionPane.showMessageDialog(null, "Guardado exitosamente");
                llenarJlist();
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Ventana);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
