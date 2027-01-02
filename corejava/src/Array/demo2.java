package Array;

public class demo2 {
//    int[] array1 = {3, 5, 3, 2, 4}; //when values are known
//    int[] array2 = new int[4];  //when values are not known
    static int[] array = {2, 4, 2, 6, 7, 5};

    public static void main(String[] args) {
        // Calling Static varaible and method from outside the main static keyword
      //  demo2 a1 = new demo2(); //do not need static if we create an obj
        System.out.println(array.length);
        System.out.println(array.length);
        System.out.println(args);
        System.out.println(array[4]);
        System.out.println(array[56]);
    }
}
