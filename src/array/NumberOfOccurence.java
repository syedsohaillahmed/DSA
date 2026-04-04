package array;

public class NumberOfOccurence {
    static void main(String[] args) {
        System.out.println("hekko");
        int [] array = {1,2,3,1,2,33,4,6, 1,1,1};
        checkNumberOfOccurence(array, 1);
    }

    public static void checkNumberOfOccurence(int[] array, int x){

        int noOfOccurence = 0;

        for (int i = 0; i < array.length ; i++) {
            if(array[i]==x){
                noOfOccurence++;
            }
        }

        System.out.println(noOfOccurence);

    }
}
