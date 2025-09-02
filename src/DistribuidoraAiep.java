import java.util.Scanner; //Importar el Scanner para leer datos de consola

public class DistribuidoraAiep {
    public static void main(String[] args) {
        //Crear objeto scanner 
        try (Scanner scanner = new Scanner (System.in)){

        //Declaracion de usuario
        String usuario;
        int edad;

        //Pedir datos de usuario
        //nombre
        System.out.print("Ingrese su usuario: "); //Muestra el mensaje por pantalla
        usuario = scanner.nextLine(); //Escanea y extrae lo ingresado por teclado para guardarlo en la variable usuario

        //edad
        System.out.print("Ingrese su edad: "); //Pide ingresar la edad
        edad = scanner.nextInt(); //Lee y guarda en variable edad

        //Mostrar datos de usuario
        System.out.println("Usuario: " + usuario);
        System.out.println("Edad: " + edad);

         scanner.nextLine(); //Esto es para limpiar el comando de entrada por el Int anterior
        
        //Declaracion de variables para distribuidora
        String marca;
        String modelo;
        int cilindrada;
        String tipoCombustible;
        int capacidadPasajeros;

        //pedir datos al usuario
        System.out.print("Ingresar marca de vehiculo: "); //Pide la marca del vehiculo por medio de mensaje en pantalla
        marca = scanner.nextLine(); //Lee y guarda el dato de tipo String en la variable de marca

        System.out.print("Ingresar modelo del vehiculo: "); //pide el modelo del vehiculo por medio de mensaje en pantalla
        modelo = scanner.nextLine(); //lee y guarda el tipo de dato String en la variable modelo

        System.out.print("Ingresar la cilindrada del vehiculo en formato cc: "); //pide la cilindrada del vehiculo por medio de mensaje
        cilindrada = scanner.nextInt(); //lee y guarda el dato de tipo Integer en la variable cilindrada

        scanner.nextLine(); //Esto es para limpiar el comando de entrada por el Int anterior

        System.out.print("Ingresar tipo de combustible: "); //pide el tipo de combustible por medio de mensaje en pantalla
        tipoCombustible = scanner.nextLine(); //lee y guarda tipo de dato String en variable tipoCombustible

        System.out.print("Ingresar la capacidad de pasajeros: "); //Pide la capacidad de pasajeros por medio de mensaje en pantalla
        capacidadPasajeros = scanner.nextInt(); //lee y guarda dato de tipo INT en variable 

        //Para mostrar los datos ingresados del vehiculo
        System.out.println("\nDatos Ingresados:");
        System.out.println("Marca Ingresada : " + marca);
        System.out.println("Modelo ingreado : " + modelo);
        System.out.println("Cilindrada ingresada : " + cilindrada);
        System.out.println("Tipo de combustible: " + tipoCombustible);
        System.out.println("Tiene una capacidad de " + capacidadPasajeros + " pasajeros");

        //Variables de despacho a domicilio:
        double totalcompra;
        double distanciakm;
        double costoDespacho = 0;

        //pedir datos de compra
        System.out.println("\nIngresar el total de la compra en pesos :");
        totalcompra = scanner.nextDouble(); //Guarda el valor de tipo double en variable totalcompra

        System.out.print("Ingresar la distancia en km: ");
        distanciakm = scanner.nextDouble(); //guarda valor de tipo double en variable

        //Calcucar costo de despacho
        if (totalcompra > 50000 && distanciakm <=20) {
            costoDespacho = 0; //calculo, si la compra es mayor a "x" valor y la distancia es menor a "x" el despacho es gratis
            System.out.println("¡Despacho gratis!"); //Mensaje correspondiente al despacho gratis
        } else if (totalcompra >=25000 && totalcompra <= 49999) { //Calculen donde si la compra es mayor a 25mil y menos que 49999 el despacho cobra
            costoDespacho = distanciakm + 150; //el valor segun la distancia 
        } else if (totalcompra < 25000) { //Ultima instancia en donde calcula el valor si la compra es menor a 25000
            costoDespacho = distanciakm * 300; //el valor segun distancia
        }

        //Mostrar resultado
        System.out.println("Costo de Despacho es de un total: $" + costoDespacho); //muestra el total del costo de despacho.

        }
    }
}

