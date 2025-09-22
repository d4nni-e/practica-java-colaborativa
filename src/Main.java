import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)

    CuentaBancaria cuenta = new CuentaBancaria(12345678, 100.000f, "luis Miguel", "COP");

    String usuario = JOptionPane.showInputDialog("Por favor digitanos que servicio deseas utilizar. \n servicios: \n \"depositar\", \"retirar\", \"consultarSaldo\"");

        if (usuario.equals("depositar")) {
        String cantidadStr = JOptionPane.showInputDialog("Indicanos la cantidad que deseas depositar");
        Double cantidad = Double.parseDouble(cantidadStr);

        cuenta.depositar(cantidad);
    }{

        CuentaBancaria cuenta = new CuentaBancaria(12345678, 100.000f, "luis Miguel", "COP");

        String usuario = JOptionPane.showInputDialog("Por favor digitanos que servicio deseas utilizar. \n servicios: \n \"depositar\", \"retirar\", \"consultarSaldo\"");

        if (usuario.equals("depositar")) {
            String cantidadStr = JOptionPane.showInputDialog("Indicanos la cantidad que deseas depositar");
            Double cantidad = Double.parseDouble(cantidadStr);

            cuenta.depositar(cantidad);
                }
        //Tipos de datos
        /*byte variable1 = 0;
        System.out.println(variable1);

        short variable2 = 1;
        System.out.println(variable2);

        int variable3 = 2;
        System.out.println(variable3);

        float variable4 = 3;
        System.out.println(variable4);

        double variable5 = 4;
        System.out.println(variable5);

        char variable6 = 'a';
        System.out.println(variable6);

        boolean variable7 = true;
        System.out.println(variable7);

        //Tipos de clases

        String nombre = "Daniela";
        System.out.println(nombre);

        Integer variable8 = 5; // int variable8 = 5;
        System.out.println(variable8);

        Double variable9 = 6.0;
        System.out.println(variable9);

        Array listado[] = new Array[5]; //matriz
        System.out.println(listado);

        List lista = new ArrayList();
        lista.add("Daniela"); //Se pueden repertir datos
        lista.add("Bravo");
        lista.add("Basante");
        System.out.println(lista);

        Boolean bool2 = false;
        System.out.println(bool2);

        Set dias = new HashSet();
        dias.add("Daniela"); //No guarda datos repetidos
        dias.add("Bravo");
        dias.add("daniela");
        System.out.println(dias);

        //Estructuras de control
        for (int i = 0; i < 5; i++) {
            System.out.println(dias);
        }

        int edad = 15;

        if (edad>18) {
            System.out.println("La edad debe ser menor a 18");

        }

        String hoy = "Lunes";
        switch (hoy) {
            case "lunes":
                System.out.println("Es el primer dia de la semana");
                break;
            case "martes":
                System.out.println("Es el segundo dia de la semana");
                break;
            default:
                System.out.println("Es fin de semana");
        }*/
        Persona persona = new Persona();
        Persona persona2 = new Persona(1080043995, "Daniela", "Bravo", 20);
        Persona persona3 = new Persona(28082025, "E", "Perla");

        System.out.println(persona2);
        System.out.println(persona3.getNombre());
        System.out.println(persona.getEdad());
        persona.setEdad(1);
        System.out.println(persona.getEdad());

        System.out.println(persona3.saludar());
        System.out.println(persona.estudiar(false));
        System.out.println(persona.estudiar());


}