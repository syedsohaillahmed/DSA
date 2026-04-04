package array;

public class CheckArraySorted {
    static void main(String[] args) {
        int [] array = {1,2,3,4,5,6};
        int [] array2 = {6,5,3};
        IncreasingSortCheck(array, 6);
    }

    public static void IncreasingSortCheck(int[] array, int x){



        for (int i = 0; i < array.length-1 ; i++) {
            if(array[i]>array[i+1]){
                System.out.println("not sorted");
                return;
            }
        }

        System.out.println("sorted");

    }
}
