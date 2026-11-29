package Sorting;
//Amazon question!!
//https://leetcode.com/problems/first-missing-positive
public class FirstMissingPositive {
    public static void main(String[] args) {
       int[] nums = {3,4,-1,1};
        System.out.println(missingNumber(nums));
    }
    static int missingNumber(int[] arr){
        int i=0;
        while(i< arr.length){

            int correct=arr[i]-1;
            //as the question asks to find the missing smallest positive number
            //so skip 0 and less than 0!
            if(arr[i]>0 && arr[i]<=arr.length && arr[i]!=arr[correct]){
                swap(arr,i,correct);
            }else{
                i++;
            }
        }

        for (int j = 0; j < arr.length; j++) {
            if(arr[j]!=j+1){
                return j+1;
            }
        }

        return arr.length+1;
    }
    static void swap(int[]arr,int first,int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
}
