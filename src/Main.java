import Persona.*;

public class Main {
    public static void main(String[] args) {
        Persona juanita=new Persona(1L, "Juanita", "López", "Junita.Lopez@hola.com" );
        juanita.setEmail("jjj");
        Direccion d=new Direccion("calle 10", "Medellin", "Antioquia", "540110", "Colombia");
        Direccion d1=new Direccion("calle 11", "Medellin", "Antioquia", "541110", "Colombia");
        juanita.agregarDireccion(d);
        juanita.agregarDireccion(d1);
        juanita.verDirecciones();
    }
}
