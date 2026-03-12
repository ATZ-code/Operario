package vista;

import modelo.Operario;
import logica.OperarioService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmOperario extends JFrame {
	OperarioService service = new OperarioService();

    JTextField txtCedula;
    JTextField txtSueldo;
    JTextField txtAntiguedad;
    JButton btnCalcular;
    JLabel lblResultado;
    JButton btnRegistrar;
    JButton btnConsultar;
    JButton btnLimpiar;
    JButton btnLista;

    public FrmOperario() {

    	btnRegistrar = new JButton("Registrar");
    	btnRegistrar.setBounds(20,140,110,30);
    	add(btnRegistrar);

    	btnConsultar = new JButton("Consultar");
    	btnConsultar.setBounds(150,140,110,30);
    	add(btnConsultar);

    	btnLimpiar = new JButton("Limpiar");
    	btnLimpiar.setBounds(20,180,110,30);
    	add(btnLimpiar);

    	btnLista = new JButton("Ver Registros");
    	btnLista.setBounds(150,180,130,30);
    	add(btnLista);
    	
    	
        setTitle("Cálculo de aumento - Operario");
        setSize(300,250);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lbl1 = new JLabel("Cédula:");
        lbl1.setBounds(20,20,100,20);
        add(lbl1);

        txtCedula = new JTextField();
        txtCedula.setBounds(120,20,120,20);
        add(txtCedula);

        JLabel lbl2 = new JLabel("Sueldo:");
        lbl2.setBounds(20,60,100,20);
        add(lbl2);

        txtSueldo = new JTextField();
        txtSueldo.setBounds(120,60,120,20);
        add(txtSueldo);

        JLabel lbl3 = new JLabel("Antigüedad:");
        lbl3.setBounds(20,100,100,20);
        add(lbl3);

        txtAntiguedad = new JTextField();
        txtAntiguedad.setBounds(120,100,120,20);
        add(txtAntiguedad);
       

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(20,230,250,20);
        add(lblResultado);
        
        btnRegistrar.addActionListener(e -> {

            String cedula = txtCedula.getText();
            double sueldo = Double.parseDouble(txtSueldo.getText());
            int antiguedad = Integer.parseInt(txtAntiguedad.getText());

            Operario op = new Operario(cedula, sueldo, antiguedad);

            boolean registrado = service.registrarOperario(op);

            if(registrado){
                JOptionPane.showMessageDialog(null,"Operario registrado");
            }else{
                JOptionPane.showMessageDialog(null,"La cédula ya existe");
            }

        });
        
        btnConsultar.addActionListener(e -> {

            String cedula = txtCedula.getText();

            Operario op = service.buscarOperario(cedula);

            if(op != null){

                double sueldoFinal = service.calcularSueldo(op);

                txtSueldo.setText(String.valueOf(sueldoFinal));
                txtAntiguedad.setText(String.valueOf(op.getAntiguedad()));

                lblResultado.setText("Sueldo final: " + sueldoFinal);

            }else{
                JOptionPane.showMessageDialog(null,"Operario no encontrado");
            }

        });
        
        btnLimpiar.addActionListener(e -> {

            txtCedula.setText("");
            txtSueldo.setText("");
            txtAntiguedad.setText("");

        });
        
        btnLista.addActionListener(e -> {

            FrmListaOperarios ventana = new FrmListaOperarios(service);
            ventana.setVisible(true);

        });    
    }
}