package AOC2026;

import java.io.File;
import java.util.Scanner;

public class AdventOfCode2 {
    public static void main(String[] args) {
        part1();
        part2();
    }

    private static void part1() {
        File input = new File("AOC-2026-inputs/input2.txt");
        try {
            Scanner inputScanner = new Scanner(input);
            String instructions = inputScanner.nextLine();
            char currentColor = 'r';
            String waypoints = "roygbvroygbv";
            int distanceTravelled = 0;
            for (int i = 0; i < instructions.length(); i++) {
                char nextColor = instructions.charAt(i);
                int startingPoint = waypoints.indexOf(currentColor);
                int endingPoint = waypoints.substring(startingPoint + 1).indexOf(nextColor) + 1;
                distanceTravelled += endingPoint;
                currentColor = nextColor;
            }
            System.out.println(distanceTravelled);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void part2() {
        File input = new File("AOC-2026-inputs/input2.txt");
        try {
            Scanner inputScanner = new Scanner(input);
            String instructions = inputScanner.nextLine();
            int distanceTravelled = 0;
            for (int i = 0; i < instructions.length(); i++) {
                distanceTravelled += 6;
            }
            System.out.println(distanceTravelled - 5);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
