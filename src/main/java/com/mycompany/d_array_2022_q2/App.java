/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.d_array_2022_q2;

import java.util.Scanner;

/**
 *
 * @author Contributor
 */
public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] provinces = {"Gauteng", "Natal", "Cape"};
        String[] propertyType = {"Flat", "Town house", "House"};
        int rows = 3;
        int columns = 3;
        double[][] prices = new double[rows][columns];
        double[] avgTot = new double[rows];
        double[] avg = new double[rows];
        for (int i = 0; i < rows; i++) {
            System.out.println("For province:" + provinces[i]);
            for (int j = 0; j < columns; j++) {
                System.out.println("For property type:" + propertyType[j]);
                prices[i][j] = sc.nextDouble();
                avgTot[i] += prices[i][j];
            }//end of inner for loop
            avg[i] = (avgTot[i]/rows);
        }//end of outer for loop
        
        for (String property : propertyType) {
            System.out.print( "\t\t" + property);
        }
        System.out.println("");
        for (int x = 0; x < rows; x++) {
            System.out.println("");
            System.out.print(provinces[x]+"\t\t");
            for (int q = 0; q < columns; q++) {
                System.out.print("R"+prices[x][q]+"\t\t");
            }
        }
        
        System.out.println("");
        for (int r = 0; r < rows; r++) {
            System.out.println("Average property prices in "+provinces[r] + " is R " +avg[r]);
        }

    }//end of main
}// end of calss
