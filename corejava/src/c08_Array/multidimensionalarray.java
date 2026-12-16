package c08_Array;

public class multidimensionalarray {
    public static void main(String[] args) {
        int[] arr = {10,20,30};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int [][] arrayOfArray = {
                {10,20,30},
                {40,60},
                {70,80,50,90}
        };
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arrayOfArray[i].length; j++) {
                System.out.print(arrayOfArray[i][j]+" ");
            }
            System.out.println();
        }

//        System.out.println("Multidimensional Array :" + arrayOfArray.length);//3
//        System.out.println("Multidimensional Array :" + arrayOfArray[2].length);//4
//        System.out.println("Multidimensional Array :" + arrayOfArray);//[[I@8efb846 hashCode
//        for(int i =0;i<arrayOfArray.length;i++){
//            System.out.println("Multidimensional Array :" + arrayOfArray[0][1]);
//        }
        System.out.println("Multidimensional Array :" + arrayOfArray[0][1]);
    }
}
