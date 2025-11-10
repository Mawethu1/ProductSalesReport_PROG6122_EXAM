/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package productsalesreport_2025;

/**
 *
 * @author Hp
 */
public class ProductSalesReport_2025 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            ProductSales salesHandler = new ProductSales();

       
        int total = salesHandler.calculateTotalSales();
        double average = salesHandler.calculateAverageSales();
        int max = salesHandler.calculateMaxSales();
        int min = salesHandler.calculateMinSales();

       
        System.out.println("--- Product Sales Report ---");
        System.out.println("Total Sales: " + total);
        System.out.println("Average Sales: " + String.format("%.2f", average));
        System.out.println("Maximum Sale: " + max);
        System.out.println("Minimum Sale: " + min);
        System.out.println("----------------------------");
    }
    }




        

    

