package logica;

import modelo.Operario;
import java.util.ArrayList;

public class OperarioService {

    private ArrayList<Operario> lista = new ArrayList<>();

    public boolean registrarOperario(Operario op){

        for(Operario o : lista){
            if(o.getCedula().equals(op.getCedula())){
                return false; // ya existe
            }
        }

        lista.add(op);
        return true;
    }

    public Operario buscarOperario(String cedula){

        for(Operario o : lista){
            if(o.getCedula().equals(cedula)){
                return o;
            }
        }

        return null;
    }

    public ArrayList<Operario> getLista(){
        return lista;
    }

    public double calcularSueldo(Operario op){

        double sueldo = op.getSueldo();
        int antiguedad = op.getAntiguedad();

        if (sueldo < 500 && antiguedad >= 10) {
            sueldo = sueldo + (sueldo * 0.20);
        }
        else if (sueldo < 500 && antiguedad < 10) {
            sueldo = sueldo + (sueldo * 0.05);
        }

        return sueldo;
    }
}