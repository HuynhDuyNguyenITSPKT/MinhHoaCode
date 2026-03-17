package tft.system;

import tft.system.template.Worker;
import tft.system.template.in.FireFighter;
import tft.system.template.in.Lumberjack;
import tft.system.template.in.Manager;
import tft.system.template.in.Postman;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public static void main(String[] args) {

            Worker w1 = new FireFighter();
            Worker w2 = new Lumberjack();
            Worker w3 = new Postman();
            Worker w4 = new Manager();

            w1.dailyRoutine();
            System.out.println();

            w2.dailyRoutine();
            System.out.println();

            w3.dailyRoutine();
            System.out.println();

            w4.dailyRoutine();
        }
}