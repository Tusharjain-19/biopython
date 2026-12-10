enum TrafficLight {
    RED(3), GREEN(2), YELLOW(1);

    int duration;

    TrafficLight(int duration) {
        this.duration = duration;
    }

    TrafficLight next() {
        TrafficLight[] all = values();
        return all[(ordinal() + 1) % all.length];
    }
}

class Signal extends Thread {
    public void run() {
        TrafficLight light = TrafficLight.RED;
        for (int i = 1; i <= 10; i++) {
            System.out.println("Change " + i + ": " + light + " for " + light.duration + " sec");
            try {
                Thread.sleep(light.duration * 1000L);
            } catch (InterruptedException e) { }
            light = light.next();
        }
    }
}

public class Program12 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("All values:");
        for (TrafficLight t : TrafficLight.values())
            System.out.println(t + " ordinal = " + t.ordinal() + ", duration = " + t.duration);
        TrafficLight g = TrafficLight.valueOf("GREEN");
        System.out.println("valueOf(\"GREEN\") = " + g + ", ordinal = " + g.ordinal());
        Signal s = new Signal();
        s.start();
        s.join();
    }
}
