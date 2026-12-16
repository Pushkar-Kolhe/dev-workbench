package c08_Array;

public class MoveZeroToBeginning {
    public static void main(String[] args) {
        int[] array = {10, 30, 0, 40, 0, 50};
        int left = 0 , right = array.length - 1;
        for(int i = array.length - 1; i >= 0; i--){
            if(array[i] != 0){
                int temp = array[i];
                array[i] = array[array.length- 1];
                array[array.length - 1] = temp;
                right--;
                left++;
            }
            while(array[i]==0){
                array[i]=array[left];

                }
            System.out.println(array[i]);
            }
        }
    }