package Algoritmos;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ficheiro {

    /*
     * Método que lê .csv e devolve um array
     */

    public static int[] LerFicheiro(String caminho) {

        File ficheiro=new File(caminho);

        Scanner leitor=null;

        try {
            leitor = new Scanner(ficheiro);
        } catch (FileNotFoundException e) {
            System.out.println("Ficheiro não encontrado");
            System.out.println("Erro: " + e); //DEBUG
        }

        //While ==> Contar os elementos
        int count = 0;
        while(leitor.hasNext()){
            leitor.next();
            count++;
        }

        leitor.close();

        //============================

        int[] n = new int[count];

        try {
            leitor = new Scanner(ficheiro);
        } catch (FileNotFoundException e) {
            System.out.println("Erro: " + e);
            return new int[0];
        }

        //While ==> Colocar os elementos .csv no vetor Aux
        int i = 0;
        while (leitor.hasNext()) {
            n[i] = leitor.nextInt();
            i++;
        }

        leitor.close();

        return n;
    }

    public static void exportarCSV(String output, String caminho) {
        PrintWriter ficheiro = null;
        try {
            ficheiro = new PrintWriter(new FileWriter(caminho, true));
        } catch (Exception e) {
            System.out.println("Erro: " + e);
            System.exit(0);
        }
        ficheiro.print(output + "\n");
        ficheiro.close();
    }

    public static void limparCSV(String caminho) {
        try {
            new PrintWriter(caminho).close();
        } catch (Exception e) {
            System.out.println("Erro: " + e);
        }
    }
}
