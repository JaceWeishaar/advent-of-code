package AOC2026;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class AdventOfCode3 {
    public static void main(String[] args) {
        ArrayList<ArrayList<Character>> forest = createForest();
        part1(forest);
        part2(forest);
    }

    private static void part1(ArrayList<ArrayList<Character>> forest) {
        System.out.println("Squares: " + scanForest(forest));
    }

    private static void part2(ArrayList<ArrayList<Character>> forest) {
        System.out.println("Squares: " + (scanForest(forest) + scanForestRotated(forest)));
    }

    private static ArrayList<ArrayList<Character>> createForest() {
        File input = new File("AOC-2026-inputs/input3.txt");
        ArrayList<ArrayList<Character>> forest = new ArrayList<>();
        try {
            Scanner inputScanner = new Scanner(input);
            while (inputScanner.hasNext()) {
                String line = inputScanner.nextLine();
                if (!line.isBlank()) {
                    ArrayList<Character> forestLine = new ArrayList<>();
                    for (int i = 0; i < line.length(); i++) {
                        forestLine.add(line.charAt(i));
                    }
                    forest.add(forestLine);
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return forest;
    }

    private static int scanForest(ArrayList<ArrayList<Character>> forest) {
        int squareCount = 0;
        char tree = '#';
        for (int i = 0; i < forest.size(); i++) {
            for (int j = 0; j < forest.size(); j++) {
                if (forest.get(i).get(j) == tree) {
                    int n = 1;
                    while (n < forest.size()) {
                        if (
                                i + n < forest.size()
                                && j + n < forest.size()
                                && forest.get(i).get(j) == tree
                                && forest.get(i + n).get(j) == tree
                                && forest.get(i).get(j + n) == tree
                                && forest.get(i + n).get(j + n) == tree
                        ) {
                            squareCount++;
                        }
                        n++;
                    }
                }
            }
        }
        return squareCount;
    }

    private static int scanForestRotated(ArrayList<ArrayList<Character>> forest) {
        int squareCount = 0;
        char tree = '#';
        for (int i = 0; i < forest.size(); i++) {
            for (int j = 0; j < forest.size(); j++) {
                if (forest.get(i).get(j) == tree) {
                    int n = 1;
                    while (n < forest.size()) {
                        int o = 1;
                        while (o < forest.size()) {
                            if (
                                    j - o >= 0
                                    && i + n < forest.size()
                                    && j + n < forest.size()
                                    && i + n + o < forest.size()
                            ) {
                                if (
                                        forest.get(i).get(j) == tree
                                        && forest.get(i + o).get(j + n) == tree
                                        && forest.get(i + n + o).get(j - o + n) == tree
                                        && forest.get(i + n).get(j - o) == tree
                                ) {
                                    squareCount++;
                                }
                            }
                            o++;
                        }
                        n++;
                    }
                }
            }
        }
        return squareCount;
    }
}
