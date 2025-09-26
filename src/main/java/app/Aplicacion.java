package app;

import model.Mascota;
import model.Veterinaria;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Aplicacion {
    public static void main(String[] args) {

        Veterinaria veterinaria=new Veterinaria("Montenegro","Amigos Peludos ","13082007");

        for (int i = 0; i < 3; i++) {
            String codigo = JOptionPane.showInputDialog("Ingrese el código de la mascota: ");
            String nombre = JOptionPane.showInputDialog("Ingrese el nombre de la mascota: ");
            String especie = JOptionPane.showInputDialog("Ingrese la especie de la mascota: ");
            String raza = JOptionPane.showInputDialog("Ingrese la raza de la mascota: ");
            byte edad = Byte.parseByte(JOptionPane.showInputDialog("Ingrese la edad de la mascota: "));
            String color = JOptionPane.showInputDialog("Ingrese el color de la mascota: ");
            String peso = JOptionPane.showInputDialog("Ingrese el peso de la mascota: ");
            String[] enfermedades = new String[4];
            for (int j = 0; j < enfermedades.length; j++) {
                enfermedades[j] = JOptionPane.showInputDialog("Ingrese las enfermedades " + (j + 1) + ": ");
            }

            Mascota mascota = new Mascota(codigo, nombre,especie, raza, edad, color,peso,  enfermedades);
            veterinaria.agregarMascota(mascota);
        }

        System.out.println("Mascotas registradas:");
        System.out.println(veterinaria.getListaMascotas());
    }
}