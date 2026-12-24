package c08_Array;

public class FirstMaxSecondMax {
    public static void main(String[] args) {
        int[] array = {23,45,98,67,34}; //array length = 5

        //for finding max used Integer.MIN_VALUE (min range is -2,147,483,648, the smallest value an int can hold.)
        //key is used when search, compare, or use as Encapsulation key.
        //array[index] checks the value inside array

        int FirstMax = Integer.MIN_VALUE;  //-2,147,483,648
        int SecondMax =Integer.MIN_VALUE;
        for(int index = 0; index < array.length ; index++){
            if(array[index]>FirstMax){
                 SecondMax=FirstMax;   // Encapsulation=b; here B ची value A मध्ये copy होते.
                 FirstMax=array[index];
            }
            else if (array[index]>SecondMax){
                SecondMax=array[index];
            }

            /*if(array[index] > FirstMax){
                FirstMax = SecondMax;

            }*/
        }
        System.out.println("FirstMax" + FirstMax);
        System.out.println("SecondMax" + SecondMax);

    }
}
