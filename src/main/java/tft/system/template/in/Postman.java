package tft.system.template.in;

import tft.system.template.Worker;

public class Postman extends Worker {
    @Override
    public void name() {
        System.out.println("====Postman");
    }

    @Override
    public void work() {
        System.out.println("Delivering mail!");
    }
}
