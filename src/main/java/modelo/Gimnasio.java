package modelo;

import java.util.ArrayList;

public class Gimnasio {
    
    private ArrayList<ClaseGrupal> listadoClases;
    private ArrayList<Socio> listadoSocios;
    public Gimnasio(){
        this.listadoClases = new ArrayList<>();
        this.listadoSocios = new ArrayList<>();
    }
    
    //Metodos auxiliares
    private ClaseGrupal buscarClase(String codigo){
        for(ClaseGrupal c: listadoClases){
            if(c.getCodigo().equalsIgnoreCase(codigo)){
                return c;
            }
        }
        return null;
    }
    
    private Socio buscarSocio(String documento){
        for(Socio s: listadoSocios){
            if(s.getDocumento().equalsIgnoreCase(documento)){
                return s;
            }
        }
        return null;
    }
    
    private int contadorClases(Socio s){
        int total=0;
        for(ClaseGrupal c: listadoClases){
            if(c.getInscritos().contains(s)){
                total++;
            }
        }
        return total;
    }

    // RF1. Clases grupales
    public String registrarClase(String codigo, String nombre, int cupo) {
        if(codigo.isBlank()){
            return "ERROR: Ingrese un codigo";
        }
        if(nombre.isBlank()){
            return "ERROR: Ingrese un nombre";
        }
        if(cupo<1){
            return "ERROR: El cupo es de minimo una persona";
        }
        if(cupo>30){
            return "ERROR: El cupo es de maximo treinta personas";
        }
       
        ClaseGrupal c = buscarClase(codigo);
        
        if(c!=null){
            return "ERROR: El codigo "+codigo+" esta repetido";
        }
        
        ClaseGrupal nuevaClase = new ClaseGrupal(codigo,nombre,cupo);
        listadoClases.add(nuevaClase);
        
        return "CLASE REGISTRADA: \n"+codigo + " | " + nombre + " | " + cupo;
    }
    
    // RF1. Clases grupales
    public String verClases() {
        if(listadoClases.isEmpty()){
            return "ERROR: Primero cree alguna clase";
        }
        
        String str="LISTADO DE CLASES: \n";
        
        for(ClaseGrupal c: listadoClases){
            str+=c.toString()+"\n";
        }
        return str;
    }
    
    // RF2. Inscribir socio
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {
        
        if(codigoClase.isBlank()){
            return "ERROR: Ingrese un codigo de clase";
        }
        if(documento.isBlank()){
            return "ERROR: Ingrese un documento";
        }
        if(nombre.isBlank()){
            return "ERROR: Ingrese un nombre";
        }
        
        ClaseGrupal c = buscarClase(codigoClase);
        
        if(c==null){
            return "ERROR: "+codigoClase+ " no existe";
        }
        
        Socio s = buscarSocio(documento);
        
        if(s==null){
            s = new Socio(documento, nombre, plan);
            listadoSocios.add(s);
        } else if(!s.getNombre().equalsIgnoreCase(nombre)){
            return "ERROR: El nombre del usuario no coincide";
        }
        
        if(c.getInscritos().contains(s)){
            return "ERROR: Este usuario ya esta inscrito";
        }
        if(c.getEspera().contains(s)){
            return "ERROR: Este usuario esta en la lista de espera";
        }
        if(s.getPlan().equals("BASICO")&&contadorClases(s)>=2){
            return "ERROR: Un usuario de plan BASICO solo puede estar inscrito en maximo 2 clases";
        }
        if(c.getInscritos().size()<c.getCupo()){
            c.getInscritos().add(s);
            return "SOCIO INSCRITO:\nPOSICION: "+c.getInscritos().size()+" "+s+"\nCLASE: "+c.getCodigo();
        }
        
        c.getEspera().add(s);
        return "EN ESPERA:\nPOSICION: "+c.getEspera().size()+" "+s+"\nCLASE: "+c.getCodigo();
    }
    
    // RF3. Cancelar inscripcion
    public String cancelar(String documento, String codigoClase) {
        if(documento.isBlank()){
            return "ERROR: Ingrese un documento";
        }
        if(codigoClase.isBlank()){
            return "ERROR: Ingrese un codigo";
        }
        Socio s = buscarSocio(documento);
        if(s==null){
            return "ERROR: El socio "+documento+" no existe";
        }
        ClaseGrupal c = buscarClase(codigoClase);
        if(c==null){
            return "ERROR: La clase "+codigoClase+" no existe";
        }
        if(!c.getInscritos().contains(s)&&!c.getEspera().contains(s)){
            return "ERROR: El socio "+documento+" no esta en la clase "+codigoClase;
        }
        if(c.getEspera().contains(s)){
            c.getEspera().remove(s);
            return "CANCELADO:\n"+s+" salio de la lista de espera de "+codigoClase;
        }
         
        c.getInscritos().remove(s);
        String str ="SUSCRIPCION CANCELADA:\n"+s+" ha sido eliminado de la clase "+codigoClase+"\n";
            
        for(Socio candidato : c.getEspera()){
            
            if(candidato.getPlan().equals("BASICO") && contadorClases(candidato)>=2){
                str += "SE SALTO: "+candidato+"\n";
            } else {
                c.getEspera().remove(candidato);
                c.getInscritos().add(candidato);
                return str+"PASA A INSCRITO: "+candidato;
        }
    }

    return str+"Nadie pudo ocupar el cupo";
}
}
