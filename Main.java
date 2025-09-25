import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el nombre del personaje:");
        String nombre = sc.nextLine();

        System.out.println("Ingrese el tipo de personaje (Mago/Guerrero):");
        String tipo = sc.nextLine();

        System.out.println("Ingrese el secreto del personaje:");
        String secreto = sc.nextLine();

        Personaje personaje;
        if (tipo.equalsIgnoreCase("Mago")) {
            personaje = new Mago(nombre, tipo, secreto);
        } else if (tipo.equalsIgnoreCase("Guerrero")) {
            personaje = new Guerrero(nombre, tipo, secreto);
        } else {
            System.out.println("Tipo de personaje no válido. Se creará un Guerrero por defecto.");
            personaje = new Guerrero(nombre, "Guerrero", secreto);
        }

        System.out.println("¿Desea revelar el secreto? (si/no):");
        String respuesta = sc.nextLine();

        if (respuesta.trim().equalsIgnoreCase("si") || respuesta.trim().equalsIgnoreCase("sí")) {
            personaje.revelarSecreto();
        } else {
            System.out.println("El secreto no será revelado.");
        }

        personaje.accion();
        sc.close();
    }
}
