package c08_Array;

public class reverse2 {
    public static void main(String[] args) {
        int [] array = {10,20,30,40,50};
        //by two pointer
        int left = 0;
        int right = array.length -1;
        while(left < right) {
            int temp = array[left];
            array[left]=array[right];
            array[right]=temp;
            left++;
            right--;
        }
        for(int i = 0;i< array.length;i++){
            System.out.print(array[i] + " ,");
        }



        }

    }
