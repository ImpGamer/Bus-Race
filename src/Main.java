import com.sun.source.doctree.EscapeTree;

import java.io.IO;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    void main() {
        Scanner input = new Scanner(System.in);
        final Map<Integer, Integer> raceLengths = Map.of(
                1, 50,
                2, 150,
                3, 250
        );

        IO.println("""
                Welcome to the bus race!
                Choose the length of the race.
                1. Short
                2. Medium
                3. Long
                """);

        IO.print("Enter your choice: ");
        int raceSize = input.nextInt();

        if(!raceLengths.containsKey(raceSize)) {
            IO.println("Invalid choice!");
            main();
        }

        short busesCount;
        do {
            IO.print("Enter count of buses to compete (min 2): ");
            busesCount = input.nextShort();

            if(busesCount < 2) IO.println("Invalid count! Please enter at least 2 buses.");
        } while(busesCount < 2);

        input.nextLine();

        String[] busNames = new String[busesCount];
        for(int i=0;i<busesCount;i++) {
            IO.print("Enter name for bus "+(i+1)+": ");
            busNames[i] = input.nextLine();
        }

        CareerManager careerManager = new CareerManager(busNames, raceLengths.get(raceSize));
        careerManager.start();
    }

}