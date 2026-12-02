package AOC2026;

import java.io.File;
import java.util.Comparator;
import java.util.Dictionary;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;
import java.util.stream.Collectors;

public class AdventOfCode1 {
    public static void main(String[] args) {
        File input = new File("AOC-2026-inputs/input1.txt");
        Map<Integer, Integer> counts = new HashMap();
        try {
            Scanner inputScanner = new Scanner(input);
            while (inputScanner.hasNext()) {
                String line = inputScanner.nextLine();
                if (!line.isBlank()) {
                    int number = Integer.parseInt(line);
                    if (counts.containsKey(number)) {
                        counts.put(number, counts.get(number) + 1);
                    } else {
                        counts.put(number, 1);
                    }
                }
            }
            System.out.println("MOST: " + multiplyMostCommonThree(counts));
            System.out.println("LEAST: " + multiplyLeastCommonThree(counts));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static int multiplyMostCommonThree(Map<Integer, Integer> counts) {
        Map<Integer, Integer> sortedMap = counts.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        return multiplyThree(sortedMap);
    }

    private static int multiplyLeastCommonThree(Map<Integer, Integer> counts) {
        Map<Integer, Integer> sortedMap = counts.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        return multiplyThree(sortedMap);
    }

    private static int multiplyThree(Map<Integer, Integer> sortedMap) {
        int multiple = 1;
        Iterator<Map.Entry<Integer, Integer>> interator = sortedMap.entrySet().iterator();
        for (int i = 0; i < 3; i++) {
            Map.Entry<Integer,Integer> entry = interator.next();
            multiple *= entry.getKey();
        }
        return multiple;
    }
}