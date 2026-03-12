package vista;

import logica.OperarioService;
import modelo.Operario;

import javax.swing.*;
import java.util.ArrayList;

public class FrmListaOperarios extends JFrame {

    JTextArea area;

    public FrmListaOperarios(OperarioService service){

        setTitle("Operarios Registrados");
        setSize(380,320);
        setLayout(null);

        area = new JTextArea();
        area.setBounds(20,20,250,220);
        add(area);

        ArrayList<Operario> lista = service.getLista();

        for(Operario o : lista){
            area.append(
                    "Cedula: " + o.getCedula() +
                    " Sueldo: " + o.getSueldo() +
                    " Antiguedad: " + o.getAntiguedad() +
                    "\n"
            );
        }
    }
}