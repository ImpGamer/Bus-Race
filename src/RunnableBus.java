import java.io.IO;
import java.util.Random;

public class RunnableBus{
    private static int busCount = 0;
    private int stepsToWin = 30;
    private int currentSteps = 0;

    private final StringBuilder[] lines;
    public final String name;

    public RunnableBus(String name) {
        busCount++;

        final String busTemplate = String.format(
                """
                 __________________________
                (_________________________@)
                /  |  |  |  |  |  |  |  || `\\
                |__|__|__|__|__|__|__|__||___\\
                |===================  %d | : |`'-._
                _|    .-.    %s             | : | ,===`\\
                '=|___/.-.\\________________|_:_|_/.-.\\|
                  \\'-'/                      \\'-'/
                """
                , busCount, name);
        this.name = name;
        lines = busTemplate
                .lines()
                .map(StringBuilder::new)
                .toArray(StringBuilder[]::new);
    }
    public RunnableBus(String name, int stepsToWin) {
        this(name);
        this.stepsToWin = stepsToWin;
    }

    public void doStep() {
        if(hasWin()) return;
        Random random = new Random();
        int stepsTaken = random.nextInt(1,4);

        for(int i=0;i<lines.length;i++) lines[i] = lines[i].insert(0, " ".repeat(stepsTaken));
        currentSteps += stepsTaken;
    }

    public void printBus() {
        String completeBus = String.join("\n", lines);
        IO.println(completeBus);
    }

    public boolean hasWin() {
        return currentSteps >= stepsToWin;
    }
}
