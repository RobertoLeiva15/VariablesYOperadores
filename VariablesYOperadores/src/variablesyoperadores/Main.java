package variablesyoperadores;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Declaración de variables");

        System.out.print("Ingrese un número entero: ");
        int numero = sc.nextInt();

        System.out.print("Ingrese un número decimal: ");
        double decimal = sc.nextDouble();
        sc.nextLine();

        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        System.out.print("¿Es estudiante? (true/false): ");
        boolean estudiante = sc.nextBoolean();

        System.out.println("\nDatos ingresados:");
        System.out.println("Entero: " + numero);
        System.out.println("Decimal: " + decimal);
        System.out.println("Nombre: " + nombre);
        System.out.println("Estudiante: " + estudiante);
        
        System.out.println("\nOperaciones matematicas");

        System.out.print("Ingrese el primer numero entero: ");
        int num1 = sc.nextInt();

        System.out.print("Ingrese el segundo numero entero: ");
        int num2 = sc.nextInt();

        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Resta: " + (num1 - num2));
        System.out.println("Multiplicacion: " + (num1 * num2));
        System.out.println("Division: " + (num1 / num2));

        System.out.println("\nOperaciones logicas");

        System.out.print("Ingrese un numero: ");
        int a = sc.nextInt();

        System.out.print("Ingrese otro numero: ");
        int b = sc.nextInt();

        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a == b: " + (a == b));

        System.out.println("(a > 0 && b > 0): " + (a > 0 && b > 0));
        System.out.println("(a > 0 || b > 0): " + (a > 0 || b > 0));
        
        System.out.println("\nClasificacion de edad");

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();

        if (edad < 12) {
            System.out.println("Nino");
        } else if (edad <= 17) {
            System.out.println("Adolescente");
        } else if (edad <= 59) {
            System.out.println("Adulto");
        } else {
            System.out.println("Adulto mayor");
        }
        
        System.out.println("\nDia de la semana");

        System.out.print("Ingrese un numero del 1 al 7: ");
        int dia = sc.nextInt();

        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sabado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Numero invalido");
        }
        
        System.out.println("\nInicio de sesion");

        sc.nextLine();

        System.out.print("Usuario: ");
        String usuario = sc.nextLine();

        System.out.print("Contrasena: ");
        String contrasena = sc.nextLine();

        String usuarioCorrecto = "admin";
        String contrasenaCorrecta = "1234";

        if (!usuario.equals(usuarioCorrecto)) {
            System.out.println("Usuario no registrado");
        } else if (!contrasena.equals(contrasenaCorrecta)) {
            System.out.println("Contrasena incorrecta");
        } else {
            System.out.println("Acceso concedido");
        }
        
        sc.close();
        
    }
}
