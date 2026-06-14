package clases;
import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    //ATRIBUTOS
    private double saldo;
    private Persona titular;
    private int numeroCuenta;
    //ATRIBUTO DE LA CLASE, NO DEL CONSTRUCTOR
    public static ArrayList<CuentaBancaria> listaCuentasBancarias = new ArrayList<>();

    //CONSTRUCTOR
    public CuentaBancaria(double saldo, Persona titular){
        this.saldo = saldo;
        this.titular = titular;

    //Para generar numero aleatorio
    Random numeroAleatorio = new Random();
    this.numeroCuenta = 100000 + numeroAleatorio.nextInt(900000);

    //Para crear una cuenta y que se agrege todo al array
    listaCuentasBancarias.add(this);
    }

    //GETTERS Y SETTERS
    public double getSaldo() {
        return this.saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return this.titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return this.numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    //DEPOSITAR DINERO
    public void depositar(double monto){
        this.saldo += monto;
        System.out.println("Deposito de: " + monto + " realizado con exito");
    }

    //RETIRAR DINERO
    public void retirar(double monto){
        if(monto > 0 && this.saldo >= monto){
            this.saldo -= monto;
            System.out.println("Retiro de: " + monto + " realizado con exito");
        } else {
            System.out.println("Lo siento, fondos insuficientes");
        }
    }

    //DESPLIEGA INFOMRACION
    public void despliegaInformacion(){
        System.out.println("\nDatos de la cuenta");
        System.out.println("Numero de cuenta: " + this.numeroCuenta);
        System.out.println("Saldo disponible: " + this.saldo);
        System.out.println("Titular de la cuenta: " + this.titular.getNombre());
    }

    //INFORMACION DE TODAS LAS CUENTAS
    public static void imprimeInformacionDeTodasLasCuentas(){
        System.out.println("Informacion de todas las cuentas bancarias");
        for(CuentaBancaria cuenta : listaCuentasBancarias){
            cuenta.despliegaInformacion();
        }
    }
}
