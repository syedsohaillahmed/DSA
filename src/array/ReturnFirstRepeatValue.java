package array;

public class ReturnFirstRepeatValue {

    static void main(String[] args) {
        int [] array = {1,5,3,4,6,3,4};
        printFirstRepeat(array);

    }

    public static void printFirstRepeat(int [] array){
        for (int i = 0; i < array.length; i++) {
            for (int j = i+1; j <array.length ; j++) {
                if(array[i]==array[j]){
                    System.out.println(array[i]);
                    return;
                }
            }

        }
    }
}
