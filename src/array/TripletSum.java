package array;

public class TripletSum {
    static void main(String[] args) {
        int[] array = {4,6,3,5,8,2};
//        int[] array = {1,4,5,6,3};
        int target = 12;
        int sount = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j=i+1;j<array.length; j++){
                for (int k=j+1;k<array.length; k++){
                    if(array[i]+array[j]+array[k] == target){
                        sount++;
                    }
                }
            }
        }
        System.out.println(sount);
    }
}
