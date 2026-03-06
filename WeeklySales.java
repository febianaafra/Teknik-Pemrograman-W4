/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PolymorphicSorting;

/**
 *
 * @author febianaafra
 */
import java.util.Scanner;

public class WeeklySales
{
    public static void main(String[] args)
    {
        Salesperson[] salesStaff = new Salesperson[10];
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter 10 salespeople (first last sales):");
        for (int i = 0; i < 10; i++) {
            String first = scan.next();
            String last = scan.next();
            int sales = scan.nextInt();
            salesStaff[i] = new Salesperson(first, last, sales);
        }
        
        Sorting.insertionSort(salesStaff);
        System.out.println ("\nRanking of Sales for the Week\n");
        for (Salesperson s : salesStaff)
        System.out.println (s);
    }
}