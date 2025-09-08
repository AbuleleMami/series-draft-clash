/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package draft.series;
import java.util.Scanner;

public class mainmenu {
    


     public void menu(){
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("LATEST SERIES - 2025");
            System.out.println("***************************************************");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String input = scanner.nextLine();
            if (!input.equals("1")) break;

            while (true) {
                System.out.println("\nPlease select one of the following menu items:");
                System.out.println("(1) Capture a new series.");
                System.out.println("(2) Search for a series.");
                System.out.println("(3) Update series age restriction");
                System.out.println("(4) Delete a series.");
                System.out.println("(5) Print series report - 2025");
                System.out.println("(6) Exit Application.");

                String option = scanner.nextLine();

                switch (option) {
                    case "1":
                        seriesConcepts.captureSeries();
                        break;
                    case "2":
                        seriesConcepts.searchSeries();
                        break;
                    case "3":
                        seriesConcepts.updateSeries();
                        break;
                    case "4":
                        seriesConcepts.deleteSeries();
                        break;
                    case "5":
                        seriesConcepts.seriesReport();
                        break;
                    case "6":
                        seriesConcepts.exitSeriesApplication();
                        break;
                    default:
                        System.out.println("Invalid option.");
                }

                System.out.println("Enter (1) to launch menu or any other key to exit");
                if (!scanner.nextLine().equals("1")) break;
            }
        }
    }
}


