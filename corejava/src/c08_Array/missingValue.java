package c08_Array;

public class missingValue {
    public static void main(String[] args) {
        int [] array = {10,20,40,50}; //missing value =30
        for(int i = 0 ; i<array.length;i++){
            if(array[i]==0){
                System.out.println(array[i]);
            }
        }
    }
}
