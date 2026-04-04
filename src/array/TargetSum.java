package array;

public class TargetSum {
    static void main(String[] args) {
        int[] array = {4,6,3,5,8,2};
        int target = 7;
        int sount = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j=i+1;j<array.length; j++){
                if(array[i]+array[j] == target){
                    sount++;
                }
            }
        }
        System.out.println(sount);
    }
}
