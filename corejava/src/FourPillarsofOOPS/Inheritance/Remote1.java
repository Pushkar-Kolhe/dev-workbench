package FourPillarsofOOPS.Inheritance;

public interface Remote1 {
    //we basically write like an pizza(); , burger(),etc menus here
    void turnoff();
    String name = "Pushkar";
}
class TVRemote1 implements Remote1{
    public void turnoff(){
        System.out.println("Turn Of the TV");
    }

    public static void main(String[] args) {
        TVRemote1 object = new TVRemote1();
        object.turnoff();
    }
}

