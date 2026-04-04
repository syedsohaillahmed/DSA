package array;

public class CheckArraySortedDescending {
    static void main(String[] args) {
        int[] array = {10,9,8,7,6};
        int[] array2 = {15,14,11,1,10,9,8,7,6};
        DescendongSortedCheck(array2);

    }

    public static void DescendongSortedCheck(int[] array){
        for (int i = 0; i < array.length-1; i++) {
            if(array[i+1]> array[i]){
                System.out.println("not sorted");
                return;
            }

        }
        System.out.println("sorted");

    }
}
