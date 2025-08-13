package Persona;

import java.util.ArrayList;

public class Persona {
    private long id;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private ArrayList<Direccion> direcciones;
    private ArrayList<CuentaBancaria> cuentas;
    public Persona() {}

    public Persona(Long id, String nombre, String apellido, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.direcciones = new ArrayList<>();
        this.cuentas = new ArrayList<>();
    }
        public void agregarDireccion(Direccion d){
           this.direcciones.add(d);
        }
        public void verDirecciones(){
        for(int i=0;i<direcciones.size();i++){
            System.out.println(this.direcciones.get(i));
        }
    }
    public void agregarCuentaBancaria(CuentaBancaria c){
        this.cuentas.add(c);
    }
    public void verCuentas(){
        for(CuentaBancaria c: this.cuentas){
            System.out.println(c);
        }
    }
    public void retirardinero(long idCuenta, long saldo){
        for (int i = 0; i<this.cuentas.size();i++){
            if (this.cuentas.get(i).getNumero() == idCuenta){
                this.cuentas.get(i).retiro(saldo);
                return;
            }
        }
        System.out.println("Saldo insuficiente");

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public ArrayList<Direccion> getDirecciones() {
        return direcciones;
    }

    public void setDirecciones(ArrayList<Direccion> direcciones) {
        this.direcciones = direcciones;
    }

    public ArrayList<CuentaBancaria> getCuentas() {
        return cuentas;
    }

    public void setCuentas(ArrayList<CuentaBancaria> cuentas) {
        this.cuentas = cuentas;
    }
}

