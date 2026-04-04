package array;

public class AMFindSecmax {
    static void main(String[] args) {
       //first step find maximu from array

        int [] array = {1,2,3,45,7,8,99,99,30,11};

        int max = Integer.MIN_VALUE;

        max =  findMax(array);

        System.out.println(max);

        for (int i=0; i<array.length; i++){
            if(array[i]==max){
                array[i] = Integer.MIN_VALUE;
            }
        }

        int secondMax = findMax(array);
        System.out.println(secondMax);


    }

    public static int findMax(int[] array){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {
            if(array[i]>max){
                max=array[i];
            }
        }
        return max;
    }
}
