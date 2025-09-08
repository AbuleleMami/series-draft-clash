/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package draft.series;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class seriesConcepts {
    public static final int MAX_SERIES = 100;
    public static seriesModel[] seriesArray = new seriesModel[MAX_SERIES];
    public static int seriesCount = 0;
    static Scanner scanner = new Scanner(System.in);

    public static void captureSeries() {
        if (seriesCount >= MAX_SERIES) {
            System.out.println("Cannot add more series, storage full.");
            return;
        }

        System.out.println("CAPTURE A NEW SERIES");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            if (isValidAge(age)) break;
        }

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();

        seriesArray[seriesCount++] = new seriesModel(id, name, age, episodes);
        System.out.println("Series processed successfully!!!");
    }

    public static void searchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();

        int index = findSeriesIndexById(id);
        if (index != -1) {
            printSeriesDetails(seriesArray[index]);
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
    }

    public static void updateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();

        int index = findSeriesIndexById(id);
        if (index != -1) {
            System.out.print("Enter the series name: ");
            seriesArray[index].seriesName = scanner.nextLine();

            String age;
            while (true) {
                System.out.print("Enter the age restriction: ");
                age = scanner.nextLine();
                if (isValidAge(age)) {
                    seriesArray[index].seriesAge = age;
                    break;
                }
            }

            System.out.print("Enter the number of episodes: ");
            seriesArray[index].numberOfEpisodes = scanner.nextLine();

            System.out.println("Series updated successfully!");
        } else {
            System.out.println("Series with ID " + id + " not found!");
        }
    }

    public static void deleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();

        int index = findSeriesIndexById(id);
        if (index != -1) {
            System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete: ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("y")) {
                // Shift all elements to the left
                for (int i = index; i < seriesCount - 1; i++) {
                    seriesArray[i] = seriesArray[i + 1];
                }
                seriesArray[--seriesCount] = null;
                System.out.println("Series with Series Id: " + id + " WAS deleted!");
            } else {
                System.out.println("Deletion cancelled.");
            }
        } else {
            System.out.println("Series with ID " + id + " not found!");
        }
    }

    public static void seriesReport() {
        if (seriesCount == 0) {
            System.out.println("No series to display.");
            return;
        }

        for (int i = 0; i < seriesCount; i++) {
            System.out.println("Series " + (i + 1));
            printSeriesDetails(seriesArray[i]);
        }
    }

    public static void exitSeriesApplication() {
        System.out.println("Thank you for using the TV Series Management App.");
        System.exit(0);
    }

    // Helper Methods

    public static int findSeriesIndexById(String id) {
        for (int i = 0; i < seriesCount; i++) {
            if (seriesArray[i].seriesId.equals(id)) return i;
        }
        return -1;
    }

    public static boolean isValidAge(String age) {
        try {
            int ageInt = Integer.parseInt(age);
            if (ageInt >= 2 && ageInt <= 18) return true;
            else System.out.println("You have entered an incorrect series age!!!");
        } catch (NumberFormatException e) {
            System.out.println("You have entered an incorrect series age!!!");
        }
        System.out.print("Please re-enter the series age >> ");
        return false;
    }

    public static void printSeriesDetails(seriesModel series) {
        System.out.println("SERIES ID: " + series.seriesId);
        System.out.println("SERIES NAME: " + series.seriesName);
        System.out.println("SERIES AGE RESTRICTION: " + series.seriesAge);
        System.out.println("NUMBER OF EPISODES: " + series.numberOfEpisodes);
    }
}


