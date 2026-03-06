/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AnotherTypeofEmployee;

/**
 *
 * @author febianaafra
 */
public class Commission extends Hourly {
    private double totalSales;
    private double commissionRate;

    //-----------------------------------------------------------------
    //  Sets up this commission employee using the specified information.
    //-----------------------------------------------------------------
    public Commission(String eName, String eAddress, String ePhone,
                      String socSecNumber, double rate, double commRate) {
        super(eName, eAddress, ePhone, socSecNumber, rate);
        commissionRate = commRate;
        totalSales = 0;  // Initialize total sales to 0
    }

    //-----------------------------------------------------------------
    //  Adds the specified sales amount to this employee's total sales.
    //-----------------------------------------------------------------
    public void addSales(double sales) {
        totalSales += sales;
    }

    //-----------------------------------------------------------------
    //  Computes and returns the pay for this commission employee.
    //-----------------------------------------------------------------
    public double pay() {
        double payment = super.pay();  // Get hourly pay from parent
        payment += totalSales * commissionRate;  // Add commission
        totalSales = 0;  // Reset total sales
        return payment;
    }

    //-----------------------------------------------------------------
    //  Returns information about this commission employee as a string.
    //-----------------------------------------------------------------
    public String toString() {
        String result = super.toString();
        result += "\nTotal Sales: " + totalSales;
        return result;
    }
}