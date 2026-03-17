package tft.system.template.in;

import tft.system.template.Worker;

public class FireFighter extends Worker {
    @Override
    public void name() {
        System.out.println("====FireFighter");
    }

    @Override
    public void work() {
        System.out.println("Fighting fires!");
    }
}
