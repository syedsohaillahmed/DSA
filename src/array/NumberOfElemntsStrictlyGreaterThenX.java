package array;

public class NumberOfElemntsStrictlyGreaterThenX {
    static void main(String[] args) {
        System.out.println("hekko");
        int [] array = {1,2,3,1,2,33,4,6,6,7, 1,1,1};
        StrictlyGreaterThenX(array, 6);
    }

    public static void StrictlyGreaterThenX(int[] array, int x){

        int StrictlyGreater = 0;

        for (int i = 0; i < array.length ; i++) {
            if(array[i]>x){
                StrictlyGreater ++;
            }
        }

        System.out.println(StrictlyGreater);

    }
}
