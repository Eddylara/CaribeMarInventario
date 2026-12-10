import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Principal {
    private JPanel VentanaP;
    private JLabel titulo;
    private JLabel subtitulo;
    private JTextField textField1;
    private JComboBox comboBox1;
    private JTextField textField2;
    private JTextField textField3;
    private JTextField textField4;
    private JTextField textField5;
    private JTextField textField6;
    private JButton agregarButton;
    private JButton editarButton;
    private JButton eliminarButton;
    private JTable table1;
    private JButton quitarSelecciónButton;
    private JLabel logo;
    private Boolean seleccionando = false;



    private boolean entradasVacias(){
        ArrayList<JTextField> camposTexto = new ArrayList<>();
        camposTexto.add(textField1);
        camposTexto.add(textField2);
        camposTexto.add(textField3);
        camposTexto.add(textField4);
        camposTexto.add(textField5);
        camposTexto.add(textField6);

        for(JTextField campo : camposTexto){
            if(campo.getText().isBlank()){
                return true;
            }
        }



     return false;
    }

    private boolean numerosEntradas(){
        ArrayList<JTextField> entradasNumero  = new ArrayList<>();
        entradasNumero.add(textField3);
        entradasNumero.add(textField6);

        for(JTextField campo : entradasNumero){
            try {
                double entrada = Double.parseDouble(campo.getText());
            }catch (NumberFormatException e){
                return true;
            }
        };
            return false;

    }

    private BaseDeDatosVehiculo baseDatos = new BaseDeDatosVehiculo();
    private TableModelVehiculos modelo = new TableModelVehiculos(baseDatos.getListaVehiculos());

    private void deshabilitarBtn(){
        textField1.setEnabled(false);
        comboBox1.setEnabled(false);
        textField2.setEnabled(false);
        textField3.setEnabled(false);
        textField4.setEnabled(false);
        textField5.setEnabled(false);
        textField6.setEnabled(false);
    }
    private void habilitarBtn(){
        textField1.setEnabled(true);
        comboBox1.setEnabled(true);
        textField2.setEnabled(true);
        textField3.setEnabled(true);
        textField4.setEnabled(true);
        textField5.setEnabled(true);
        textField6.setEnabled(true);
    }
    private void vaciarBtn(){
        textField1.setText("");
        textField2.setText("");
        textField3.setText("");
        textField4.setText("");
        textField5.setText("");
        textField6.setText("");
    }
    public Principal() {
        //LOGO
        ImageIcon icon = (ImageIcon) logo.getIcon();
        Image image = icon.getImage();
        Image reducida = image.getScaledInstance(160,-1,Image.SCALE_SMOOTH);
        logo.setIcon(new ImageIcon(reducida));


        table1.setModel(modelo);
        comboBox1.setModel(new DefaultComboBoxModel(TipoVehiculo.values()));
        table1.getSelectionModel().setSelectionMode(0);
        editarButton.setEnabled(seleccionando);
        eliminarButton.setEnabled(seleccionando);
        table1.getSelectionModel().addListSelectionListener(e ->
        {
            if(e.getValueIsAdjusting() && table1.getSelectedRow() !=-1){

                seleccionando = true;
                agregarButton.setText("Agregar");
                editarButton.setEnabled(seleccionando);
                eliminarButton.setEnabled(seleccionando);

                Vehiculo seleccion = baseDatos.getListaVehiculos().get(table1.getSelectedRow());

                textField1.setText(seleccion.getPlaca());
                textField2.setText(seleccion.getColor());
                textField3.setText(seleccion.getCapacidad().toString());
                textField4.setText(seleccion.getMarca());
                textField5.setText(seleccion.getModelo());
                textField6.setText(seleccion.getCilindrada().toString());
                deshabilitarBtn();








            }

        });

        //QUITO SELECCION
        quitarSelecciónButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seleccionando = false;
                agregarButton.setText("Agregar");
                agregarButton.setEnabled(true);
                editarButton.setEnabled(seleccionando);
                eliminarButton.setEnabled(seleccionando);

                habilitarBtn();
                vaciarBtn();



                table1.clearSelection();
            }
        });

        //EDITANDO
        editarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarButton.setEnabled(false);
                // la placa no debe ser igual a otra
                // no debe contener espacios vacios
                // se debe restringir las letras en los numeros
                habilitarBtn();
                agregarButton.setText("Guardar");
                agregarButton.setEnabled(true);


            }
        });

        //ELIMINAR
        eliminarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Vehiculo seleccionado = baseDatos.getListaVehiculos().get(table1.getSelectedRow());
                baseDatos.eliminarVehiculo(seleccionado);
                modelo.setLista(baseDatos.getListaVehiculos());
                modelo.actualizarTabla();
                quitarSelecciónButton.doClick();
            }
        });
        //AGREGAR GUARDAR
        agregarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Entrada Vacia
                if(entradasVacias()){
                    JOptionPane.showMessageDialog(null, "No puedes ingresar espacios vacios");
                } else if (numerosEntradas()){
                    JOptionPane.showMessageDialog(null, "Debes ingresar numeros en los campos");
                }else {
                if(agregarButton.getText().equals("Agregar")){
                    Vehiculo nuevo = new Vehiculo(textField1.getText(),(TipoVehiculo) comboBox1.getSelectedItem(), textField2.getText(),Integer.valueOf(textField3.getText()),textField4.getText(),textField5.getText(),Double.valueOf(textField6.getText()));
                    baseDatos.agregarVehiculo(nuevo);
                    modelo.setLista(baseDatos.getListaVehiculos());
                    modelo.actualizarTabla();
                }

                if(agregarButton.getText().equals("Guardar")){
                    Vehiculo seleccionado = baseDatos.getListaVehiculos().get(table1.getSelectedRow());
                    Vehiculo nuevo =new Vehiculo(textField1.getText(),(TipoVehiculo) comboBox1.getSelectedItem(),textField2.getText(),Integer.valueOf(textField3.getText()),textField4.getText(),textField5.getText(),Double.valueOf(textField6.getText()));

                    // CUANDO HAGO EL INTERCAMBIO
                    if(!baseDatos.verificarExistencia(nuevo) || (seleccionado.equals(nuevo))){
                    baseDatos.editarVehiculo(seleccionado,nuevo);
                    modelo.setLista(baseDatos.getListaVehiculos());
                    modelo.actualizarTabla();

                    }else{
                        JOptionPane.showMessageDialog(null, "No puede haber placas duplicadas");
                    }

                    quitarSelecciónButton.doClick();
                }
                }

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("CARIBE MAR");
        frame.setContentPane(new Principal().VentanaP);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(600,820);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
