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
public class ProductSales implements IProducts {
    // Months
        String[] Quarters = {"Quarter1", "Quarter2", "Quarter3"};
        int[] years = {1, 2};
        int[][] Sales = {
            {300, 250},  // Quater1
            {150, 200},  // Quater2
            {700, 600}   // Quater3
        };

    @Override
    public int calculateTotalSales() {
        int total = 0;
        for (int[] quarterSales : Sales) {
            for (int sale : quarterSales) {
                total += sale;
            }
        }
        return total;
    }

    @Override
    public double calculateAverageSales() {
        int total = calculateTotalSales();
        int totalEntries = 0;
        for (int[] quarterSales : Sales) {
            totalEntries += quarterSales.length;
        }
        return (double) total / totalEntries;
    }

    @Override
    public int calculateMaxSales() {
        int max = Sales[0][0]; 
        for (int[] quarterSales : Sales) {
            for (int sale : quarterSales) {
                if (sale > max) {
                    max = sale;
                }
            }
        }
        return max;
    }

    @Override
    public int calculateMinSales() {
        int min = Sales[0][0]; 
        for (int[] quarterSales : Sales) {
            for (int sale : quarterSales) {
                if (sale < min) {
                    min = sale;
                }
            }
        }
        return min;
    }
}

