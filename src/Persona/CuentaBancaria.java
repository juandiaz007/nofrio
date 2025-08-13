package Persona;

public class CuentaBancaria {
    static long count = 0;
    private long numero;
    private long saldo;
    public  CuentaBancaria(){
        numero = ++count;
        this.saldo = 0;
    }
    public CuentaBancaria(long saldo){
        numero = ++count;
        this.saldo = saldo;
    }
    public void deposito(long valor){
        this.saldo+=valor;
    }
    public void retiro(long valor){
        if (valor>this.saldo){
            System.out.println("Saldo insuficiente");
            System.out.println("Hola");
        }
       else {
           this.saldo-=valor;
        }
    }
    public long getBalance() {
        return this.saldo;
    }
    public long getNumero() {
        return this.numero;
    }
}
