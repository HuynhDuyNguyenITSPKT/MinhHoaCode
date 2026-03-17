package tft.system.template.in;

import tft.system.template.Worker;

public class Manager extends Worker {
    @Override
    public void name() {
        System.out.println("====Manager");
    }

    @Override
    public void work() {
        System.out.println("Managing the company!");
    }

    @Override
    public void relax() {
        System.out.println("Playing golf!");
    }
}