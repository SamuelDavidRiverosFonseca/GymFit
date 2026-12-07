package modelo;

import java.util.ArrayList;

public class ClaseGrupal {
    private String codigo;
    private String nombre;
    private int cupo;
    private ArrayList<Socio> inscritos;
    private ArrayList<Socio> espera;

    public ClaseGrupal(String codigo, String nombre, int cupo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupo = cupo;
        this.inscritos = new ArrayList<>();
        this.espera = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCupo() {
        return cupo;
    }

    public ArrayList<Socio> getInscritos() {
        return inscritos;
    }

    public ArrayList<Socio> getEspera() {
        return espera;
    }

    @Override
    public String toString() {
        return codigo + " | " + nombre + " | " + "Inscritos: "+ inscritos.size()+ " de "+ cupo
               + "\nInscritos:\n" + inscritos + "\nEn espera:\n" + espera +"\n";
    }
    
    
    
}
