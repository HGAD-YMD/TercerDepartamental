package org.HGAD;
import java.util.Scanner;

public class Main {
    public static int AuxiliarMaterias = 0;
    public static int AuxiliarAlumnos = 0;
    public static int FilasCalificaciones = 0;
    public static int ColumnasCalificaciones = 0;
    public static int AuxiliarPromedios = 0;

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   TERCER DEPARTAMENTAL");
        System.out.println("=========================================");
        System.out.println("");
        System.out.println("Alumno: Hernandez Garcia Angel David");
        System.out.println("Boleta: 2026090033");
        System.out.println("Grupo 3IM10");
        System.out.println("Proyecto: Sistema de control");
        System.out.println("          de calificaciones escolares");
        System.out.println("");
        System.out.println("=========================================");
        config();
    }

    public static void config() {
        System.out.println("=========================================");
        System.out.println("        CONFIGURACION DEL SISTEMA");
        System.out.println("=========================================");
        System.out.println("");
        System.out.print("Numero de alumnos: ");
        int alumnos = scanner.nextInt();
        AuxiliarAlumnos = alumnos;
        AuxiliarPromedios = alumnos;
        System.out.print("Numero de Materias: ");
        int materias = scanner.nextInt();
        AuxiliarMaterias = materias;
        FilasCalificaciones = alumnos;
        ColumnasCalificaciones = materias;
        String[] Materias = new String[AuxiliarMaterias];
        String[] Alumnos = new String[AuxiliarAlumnos];
        int[][] Calificaciones = new int[FilasCalificaciones][ColumnasCalificaciones];

        boolean[] Promedios = new boolean[AuxiliarPromedios];
        System.out.println("");
        Materias[0] = scanner.nextLine();
        for (int i = 0; i < Materias.length; i++) {
            System.out.print("Nombre de la Materia " + (i+1) + ": ");
            Materias[i] = scanner.nextLine();
        }
        System.out.println("Configuracion cambiada con exito");
    }
}