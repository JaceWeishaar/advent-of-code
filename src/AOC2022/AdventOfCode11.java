package AOC2022;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class AdventOfCode11 {
    public static void main(String[] args) {
        part1();
        part2();
    }

    public static void part1() {
        File input = new File("AOC-2022-inputs/input11.txt");
        int cycle = 0;
        int x = 1;
        int total = 0;
        ArrayList<Integer> signalStrenths = new ArrayList<>();
        boolean addCycle = false;
        String line = "";
        try {
            Scanner scanner = new Scanner(input);

            while (scanner.hasNextLine()) {
                cycle++;
                if (!addCycle) {
                    if (line.length() > 5)
                        x += Integer.parseInt(line.substring(5));
                    line = scanner.nextLine();
                }
                if (cycle % 40 == 20) {

                    signalStrenths.add(cycle * x);
                }
                if (!line.contains("noop")) {
                    addCycle = !addCycle;
                }
            }

            for (int i = 0; i < signalStrenths.size(); i++) {
                total += signalStrenths.get(i);
            }

            System.out.println(total);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void part2() {

    }
}
