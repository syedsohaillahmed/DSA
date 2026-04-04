package array;

public class LastOccurenceINGivenElementX {
    static void main(String[] args) {
        System.out.println("hekko");
        int [] array = {1,2,3,1,2,33,4,6, 1,1,1};
        lastOccurence(array, 6);
    }

    public static void lastOccurence(int[] array, int x){

        int lastOccurence = -1;

        for (int i = 0; i < array.length ; i++) {
            if(array[i]==x){
                lastOccurence = i;
            }
        }

        System.out.println(lastOccurence);

    }
}
