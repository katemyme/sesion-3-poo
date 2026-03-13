package main;

import javax.swing.*;
import java.util.Scanner;

public class VariableReferencia {
    public static void main(String[] args) {
//        Scanner leer = new Scanner(System.in);
//        System.out.print(" Dimer cual es tu nombre ");
//        String nombre = leer.nextLine();
        String nombre = JOptionPane.showInputDialog(" dime tu nombre. ");
//        System.out.println(" El nombre es: "+ nombre);
        String mensaje = "hola "+ nombre;
        JOptionPane.showMessageDialog(null,
                mensaje + " " +
                        "Bienvenido al uam");

    }
}
