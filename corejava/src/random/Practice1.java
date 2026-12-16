package random;

public class Practice1 {
    public static void main(String[] args) {
    int [] array = {20,90,500,60};
    int FirstMax = Integer.MIN_VALUE;
    for (int i = 0; i < array.length; i++) {
        if(array[i]>FirstMax){
            FirstMax = array[i];
        }
    } System.out.println("FirstMax:-" + FirstMax);

    }
}
