package tft.system.template;

public abstract class Worker {

    // Template Method
    public final void dailyRoutine() {
        name();
        getUp();
        eatBreakfast();
        goToWork();
        work();          // khác nhau
        returnHome();
        relax();         // hook
        sleep();
    }

    public abstract void name();

    public void getUp() {
        System.out.println("Getting up...");
    }

    public void eatBreakfast() {
        System.out.println("Eating breakfast...");
    }

    public void goToWork() {
        System.out.println("Going to work...");
    }

    // Abstract
    public abstract void work();

    public void returnHome() {
        System.out.println("Returning home...");
    }

    // Hook
    public void relax() {
        System.out.println("Relaxing...");
    }

    public void sleep() {
        System.out.println("Sleeping...");
    }
}