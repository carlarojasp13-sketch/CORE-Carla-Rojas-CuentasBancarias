import clases.Persona;
import clases.CuentaBancaria;
public class Aplicacion {
    public static void main(String[] args) {
        //INSTANCIAS DE PERSONAS
        Persona persona1 = new Persona("Adam", 32);
        Persona persona2 = new Persona("Susana", 48);
        Persona persona3 = new Persona("Adolfo", 46);

        //INSTANCIAS DE CUENTAS BANCARIAS
        CuentaBancaria cuenta1 = new CuentaBancaria(100, persona1);
        CuentaBancaria cuenta2 = new CuentaBancaria(140, persona2);
        CuentaBancaria cuenta3= new CuentaBancaria(370, persona3);


        //MOVIMIENTOS CUENTA1
        System.out.println("\nMovimientos cuenta Adam");
        cuenta1.depositar(300);
        System.out.println("Saldo de la cuenta: " + cuenta1.getSaldo());
        cuenta1.retirar(30);
        System.out.println("Saldo de la cuenta: "+ cuenta1.getSaldo());

        //MOVIMEINTOS CUENTA 2
        System.out.println("\nMovimientos cuenta Susana");
        cuenta2.depositar(200);
        System.out.println("Saldo de la cuenta: " + cuenta2.getSaldo());
        cuenta2.depositar(100);
        System.out.println("Saldo de la cuenta: " + cuenta2.getSaldo());

        //MOVIMIENTOS CUENTA 3
        System.out.println("\nMovimientos cuenta Adolfo");
        cuenta3.depositar(1000);
        System.out.println("Saldo de la cuenta: " + cuenta3.getSaldo());

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
