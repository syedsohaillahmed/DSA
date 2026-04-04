package array;

import java.sql.Array;
import java.util.Arrays;

public class GetFirstAndLastNumberOfarray {

    static void main(String[] args) {
        int [] array = {1, 2, 34, 5, 7, 8, 4, 7};

        Arrays.sort(array);

        int[] smallestandLargest = {array[0], array[array.length-1]};
        for (int ans: smallestandLargest){
            System.out.println(ans);
        }




    }
}
