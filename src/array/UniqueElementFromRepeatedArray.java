package array;

public class UniqueElementFromRepeatedArray {

    static void main(String[] args) {
        int [] array = {1,2,3,4,3,2,1};
        for (int i = 0; i < array.length; i++) {
            for (int j = i+1; j <array.length ; j++) {
                if (array[i] == array[j]){
                    array[i] = -1;
                    array[j] =-1;
                }

            }



        }

        for (int i = 0; i <array.length ; i++) {
            if(array[i]>0){
                System.out.println(array[i]);
            }
        }
    }
}
