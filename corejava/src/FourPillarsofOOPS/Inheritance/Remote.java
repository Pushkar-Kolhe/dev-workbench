package FourPillarsofOOPS.Inheritance;
// ABSTARCTION
//Hiding complex data and  Hiding implementation details
// EX:- ATM
    /*
    Required abstract class
    Required interface
    override is mandatory for child from parent
    */
public abstract class Remote {
    abstract void turnOn();
}

class TVRemote extends Remote {
    @Override
    void turnOn() {
        System.out.println("TV is ON");
    }


    public static void main(String[] args) {
        TVRemote object = new TVRemote();
        object.turnOn();
    }

}