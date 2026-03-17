package tft.system.template.in;

import tft.system.template.Worker;

public class Lumberjack extends Worker {

    @Override
    public void name() {
        System.out.println("====Lumberjack");
    }

    @Override
    public void work() {
        System.out.println("Cutting trees!");
    }
}
