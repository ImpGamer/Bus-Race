import java.io.IO;
import java.util.Arrays;
import java.util.Random;

public class CareerManager extends Thread{
    private final RunnableBus[] buses;
    private final int raceLength;

    public CareerManager(String[] busesNames, int raceLength) {
        this.raceLength = raceLength;
        buses = new RunnableBus[busesNames.length];
        for(int i=0;i<buses.length;i++) {
            String busName = busesNames[i];
            buses[i] = new RunnableBus(busName, raceLength);
        }
    }

    @Override
    public void run() {
        try {
            this.startCareer();
        } catch(InterruptedException ex) {
            IO.println("Carrera interrumpida! "+ex.getMessage());
        }
    }

    private void startCareer() throws InterruptedException {
        printHighWay();

        IO.println("Iniciando carrera en ");
        for(int i=3 ;i > 0; i--) {
            IO.print(i+" ");
            sleep(1000);
        }

        Random random = new Random();
        while(Arrays.stream(buses).noneMatch(RunnableBus::hasWin)) {
            for(int i =0;i<50;i++) IO.println();

            for(var b : buses) b.doStep();
            printHighWay();

            for(var b : buses) {
                if(b.hasWin()) {
                    IO.println(b.name +" ha ganado la carrera!");
                    break;
                }
            }

            sleep(random.nextLong(200, 800));
        }
    }

    private void printHighWay() {
        for (int i = 0; i < buses.length; i++) {
            if (i == 0) IO.println("-".repeat(raceLength));

            buses[i].printBus();
            IO.println("-".repeat(raceLength));
        }
    }

}
